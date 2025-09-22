package az.tarkhangurbanli.ecommerce.orderline;

public record OrderLineRequest(
        Long id,
        Long orderId,
        Long productId,
        Double quantity
) {
}
