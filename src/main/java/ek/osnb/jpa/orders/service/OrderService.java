package ek.osnb.jpa.orders.service;


import ek.osnb.jpa.orders.dto.OrderDTO;
import ek.osnb.jpa.orders.dto.OrderLineDTO;
import ek.osnb.jpa.orders.dto.OrderUpdateDTO;
import ek.osnb.jpa.orders.model.OrderStatus;

import java.util.List;

public interface OrderService {
    List<OrderDTO.OrderDto> getAllOrders(OrderStatus status);
    OrderDTO.OrderDto getOrderById(Long id);
    OrderDTO.OrderDto createOrder(OrderDTO.OrderDto orderDto);
    OrderDTO.OrderDto updateOrder(Long id, OrderDTO.OrderDto orderDto);
    void deleteOrder(Long id);
    OrderDTO.OrderDto addOrderLine(Long orderId, OrderLineDTO.OrderLineDto orderLineDto);
    OrderDTO.OrderDto removeOrderLine(Long orderId, Long orderLineId);
    OrderDTO.OrderDto updateOrderStatus(Long id, OrderUpdateDTO.OrderUpdateDto orderUpdateDto);
}
