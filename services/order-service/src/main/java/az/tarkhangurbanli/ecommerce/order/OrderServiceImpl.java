package az.tarkhangurbanli.ecommerce.order;

import az.tarkhangurbanli.ecommerce.customer.CustomerClient;
import az.tarkhangurbanli.ecommerce.exception.BusinessException;
import az.tarkhangurbanli.ecommerce.kafka.OrderConfirmation;
import az.tarkhangurbanli.ecommerce.kafka.OrderProducer;
import az.tarkhangurbanli.ecommerce.orderline.OrderLineRequest;
import az.tarkhangurbanli.ecommerce.orderline.OrderLineService;
import az.tarkhangurbanli.ecommerce.payment.PaymentClient;
import az.tarkhangurbanli.ecommerce.payment.PaymentRequest;
import az.tarkhangurbanli.ecommerce.product.ProductClient;
import az.tarkhangurbanli.ecommerce.product.PurchaseRequest;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository repository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;

    @Override
    public Long createOrder(OrderRequest request) {

        // check the customer --> customer-service
        var customer = this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(() -> new BusinessException("Cannot create order:: No Customer exists with the provided ID: " + request.customerId()));

        // purchase the products --> product-service
        var purchaseProducts = this.productClient.purchaseProducts(request.products());

        var order = this.repository.save(mapper.toOrder(request));

        for (PurchaseRequest purchaseRequest : request.products()) {
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                            null,
                            order.getId(),
                            purchaseRequest.productId(),
                            purchaseRequest.quantity()
                    )
            );

        }

        // start payment process
        var paymentRequest = new PaymentRequest(
                request.totalAmount(),
                request.paymentMethod(),
                order.getId(),
                order.getReference(),
                customer
        );

        try {
            paymentClient.pay(paymentRequest);
        } catch (FeignException e) {
            // Optionally update order status to PAYMENT_FAILED here, if your model supports it.
            // repository.updateStatus(order.getId(), OrderStatus.PAYMENT_FAILED);
            throw new BusinessException("Payment service unavailable. Please try again later.");
        }

        // send the order confirmation --> notification-service (kafka)
        orderProducer.sendOrderConfirmation(
                new OrderConfirmation(
                        request.reference(),
                        request.totalAmount(),
                        request.paymentMethod(),
                        customer,
                        purchaseProducts
                )
        );
        return order.getId();
    }

    @Override
    public List<OrderResponse> findAllProducts() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public OrderResponse findByOrderId(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new BusinessException("Cannot find order with ID: " + id));
    }

}
