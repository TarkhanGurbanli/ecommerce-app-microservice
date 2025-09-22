package az.tarkhangurbanli.ecommerce.product;

import az.tarkhangurbanli.ecommerce.category.Category;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductRequest(

        @NotNull(message = "Product name is required")
        String name,

        @NotNull(message = "Product description is required")
        String description,

        @Min(value = 0, message = "Product available quantity must be greater than or equal to zero")
        Double availableQuantity,

        @Min(value = 0, message = "Product price must be greater than or equal to zero")
        BigDecimal price,

         Long categoryId
) {
}
