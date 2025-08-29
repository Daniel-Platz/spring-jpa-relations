package ek.osnb.jpa.orders.service;


import ek.osnb.jpa.orders.dto.OrderDTO;
import ek.osnb.jpa.orders.model.OrderStatus;

import java.util.List;

public interface OrderService {
    List<OrderDTO.OrderDto> getAllOrders(OrderStatus status);
    OrderDTO.OrderDto getOrderById(Long id);
    OrderDTO.OrderDto createOrder(OrderDTO.OrderDto orderDto);
    OrderDTO.OrderDto updateOrder(Long id, OrderDTO.OrderDto orderDto);
    void deleteOrder(Long id);
}
