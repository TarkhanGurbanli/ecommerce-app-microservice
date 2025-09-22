package az.tarkhangurbanli.ecommerce.orderline;

import java.util.List;

public interface OrderLineService {
    Long saveOrderLine(OrderLineRequest orderLineRequest);

    List<OrderLineResponse> findAllByOrderId(Long orderId);
}
