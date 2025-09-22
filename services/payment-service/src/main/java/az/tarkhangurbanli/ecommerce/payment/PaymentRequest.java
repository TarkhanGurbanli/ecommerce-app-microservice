package az.tarkhangurbanli.ecommerce.payment;

import az.tarkhangurbanli.ecommerce.customer.Customer;

import java.math.BigDecimal;

public record PaymentRequest(
        Long id,
        BigDecimal amount,
        PaymentMethod paymentMethod,
        Long orderId,
        String orderReference,
        Customer customer
) {
}
