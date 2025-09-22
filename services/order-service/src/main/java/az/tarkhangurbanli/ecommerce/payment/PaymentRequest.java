package az.tarkhangurbanli.ecommerce.payment;

import az.tarkhangurbanli.ecommerce.customer.CustomerResponse;
import az.tarkhangurbanli.ecommerce.order.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Long orderId,
        String orderReference,
        CustomerResponse customer
) {
}
