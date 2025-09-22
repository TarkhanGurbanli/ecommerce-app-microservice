package az.tarkhangurbanli.ecommerce.kafka;

import az.tarkhangurbanli.ecommerce.customer.CustomerResponse;
import az.tarkhangurbanli.ecommerce.order.PaymentMethod;
import az.tarkhangurbanli.ecommerce.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customer,
        List<PurchaseResponse> products
) {
}
