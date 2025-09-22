package az.tarkhangurbanli.ecommerce.order;

import java.util.List;

public interface OrderService {
    Long createOrder(OrderRequest request);

    List<OrderResponse> findAllProducts();

    OrderResponse findByOrderId(Long id);
}
