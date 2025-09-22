package az.tarkhangurbanli.ecommerce.kafka.order;

import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

public record Product(
        Long productId,
        String name,
        String description,
        BigDecimal price,
        Document quantity
) {
}
