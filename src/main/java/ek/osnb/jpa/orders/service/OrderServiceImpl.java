package ek.osnb.jpa.orders.service;

import ek.osnb.jpa.orders.dto.OrderDTO;
import ek.osnb.jpa.orders.dto.OrderLineDTO;
import ek.osnb.jpa.orders.dto.OrderMapper;
import ek.osnb.jpa.orders.dto.OrderUpdateDTO;
import ek.osnb.jpa.orders.model.Order;
import ek.osnb.jpa.orders.model.OrderLine;
import ek.osnb.jpa.orders.model.OrderStatus;
import ek.osnb.jpa.orders.repository.OrderLineRepository;
import ek.osnb.jpa.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderLineRepository orderLineRepository;

    public OrderServiceImpl(OrderRepository orderRepository, OrderLineRepository orderLineRepository) {
        this.orderRepository = orderRepository;
        this.orderLineRepository = orderLineRepository;
    }

    @Override
    public List<OrderDTO.OrderDto> getAllOrders(OrderStatus status) {
        List<Order> orders = orderRepository.findAll();
        List<OrderDTO.OrderDto> orderDtos = new ArrayList<>();
        for (var order : orders) {
            orderDtos.add(OrderMapper.toDto(order));
        }
        return orderDtos;
    }

    @Override
    public OrderDTO.OrderDto getOrderById(Long id) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isPresent()) {
            return OrderMapper.toDto(order.get());
        }
        throw new RuntimeException("Order not found with id: " + id);
    }

    @Override
    public OrderDTO.OrderDto createOrder(OrderDTO.OrderDto orderDto) {
        Order order = OrderMapper.toEntity(orderDto);
        order.setId(null); // Ensure the ID is null for new entities
        return OrderMapper.toDto(orderRepository.save(order));
    }

    @Override
    public OrderDTO.OrderDto updateOrder(Long id, OrderDTO.OrderDto orderDto) {
        Optional<Order> existingOrder = orderRepository.findById(id);
        if (existingOrder.isPresent()) {
            Order order = OrderMapper.toEntity(orderDto);
            Order updatedOrder = existingOrder.get();
            updatedOrder.setOrderDate(order.getOrderDate());
            updatedOrder.setStatus(order.getStatus());
            updatedOrder.clearOrderLines();
            for (var line : order.getOrderLines()) {
                updatedOrder.addOrderLine(line);
            }
            return OrderMapper.toDto(orderRepository.save(updatedOrder));
        }
        throw new RuntimeException("Order not found with id: " + id);
    }

    @Override
    public void deleteOrder(Long id) {
        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
        } else {
            throw new RuntimeException("Order not found with id: " + id);
        }
    }
    @Override
    public OrderDTO.OrderDto addOrderLine(Long id, OrderLineDTO.OrderLineDto orderLineDto) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isEmpty()) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        Order existingOrder = order.get();
        var line = OrderMapper.toEntity(orderLineDto);
        existingOrder.addOrderLine(line);
        return OrderMapper.toDto(orderRepository.save(existingOrder));

    }

    @Override
    public OrderDTO.OrderDto removeOrderLine(Long id, Long orderLineId) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isEmpty()) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        Order existingOrder = order.get();
        OrderLine lineToRemove = null;

        for (var line : existingOrder.getOrderLines()) {
            if (line.getId().equals(orderLineId)) {
                lineToRemove = line;
                break;
            }
        }
        if (lineToRemove == null) {
            throw new RuntimeException(
                    "OrderLine not found with id: " + orderLineId + " in order " + id
            );
        }
        existingOrder.removeOrderLine(lineToRemove);
        return OrderMapper.toDto(orderRepository.save(existingOrder));
    }
    @Override
    public OrderDTO.OrderDto updateOrderStatus(Long id, OrderUpdateDTO.OrderUpdateDto orderUpdateDto) {
        Optional<Order> existingOrder = orderRepository.findById(id);
        if (existingOrder.isEmpty()) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        Order order = existingOrder.get();
        order.setStatus(OrderStatus.valueOf(orderUpdateDto.status()));
        Order updatedOrder = orderRepository.save(order);
        return OrderMapper.toDto(updatedOrder);
    }
}