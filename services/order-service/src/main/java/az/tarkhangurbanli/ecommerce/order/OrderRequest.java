package az.tarkhangurbanli.ecommerce.order;

import az.tarkhangurbanli.ecommerce.product.PurchaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
        String reference,

        @Positive(message = "Total amount must be greater than zero")
        BigDecimal totalAmount,

        @NotNull(message = "Customer should be present")
        @NotEmpty(message = "Customer should be present")
        @NotBlank(message = "Customer should be present")
        String customerId,
        Long productId,

        @NotNull(message = "Payment method should be precised")
        PaymentMethod paymentMethod,

        @NotEmpty(message = "You should at least purchase one product")
        List<PurchaseRequest> products
) {
}
