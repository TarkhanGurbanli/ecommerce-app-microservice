package az.tarkhangurbanli.ecommerce.order;

import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public Order toOrder(OrderRequest request){
        return new Order(
                request.reference(),
                request.totalAmount(),
                request.customerId(),
                request.productId(),
                request.paymentMethod()
        );
    }

    public OrderResponse toResponse(Order order){
        return new OrderResponse(
                order.getId(),
                order.getReference(),
                order.getTotalAmount(),
                order.getPaymentMethod(),
                order.getCustomerId()
        );
    }

}
