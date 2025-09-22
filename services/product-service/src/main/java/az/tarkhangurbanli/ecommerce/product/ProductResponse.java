package az.tarkhangurbanli.ecommerce.product;

import java.math.BigDecimal;

public record ProductResponse(
        String name,
        String description,
        Double availableQuantity,
        BigDecimal price,
        Long categoryId
) {
}
