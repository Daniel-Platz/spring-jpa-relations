package ek.osnb.jpa.orders.controller;

import ek.osnb.jpa.orders.dto.OrderDTO;
import ek.osnb.jpa.orders.dto.OrderLineDTO;
import ek.osnb.jpa.orders.dto.OrderUpdateDTO;
import ek.osnb.jpa.orders.model.OrderStatus;
import ek.osnb.jpa.orders.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<OrderDTO.OrderDto>> getAllOrders(@RequestParam(required = false) OrderStatus status) {
        return ResponseEntity.ok(orderService.getAllOrders(status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO.OrderDto> getOrderById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(orderService.getOrderById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping
    public ResponseEntity<OrderDTO.OrderDto> createOrder(@RequestBody OrderDTO.OrderDto orderDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(orderDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderDTO.OrderDto> updateOrder(@PathVariable Long id, @RequestBody OrderDTO.OrderDto orderDto) {
        try {
            return ResponseEntity.ok(orderService.updateOrder(id, orderDto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        try {
            orderService.deleteOrder(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/{id}/order-lines")
    public ResponseEntity<OrderDTO.OrderDto> addOrderLine(@PathVariable Long id, @RequestBody OrderLineDTO.OrderLineDto orderLineDto) {
        try {
            return ResponseEntity.ok(orderService.addOrderLine(id, orderLineDto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}/order-lines/{orderLineId}")
    public ResponseEntity<OrderDTO.OrderDto> removeOrderLine(@PathVariable Long id, @PathVariable Long orderLineId) {
        try {
            return ResponseEntity.ok(orderService.removeOrderLine(id, orderLineId));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<OrderDTO.OrderDto> updateOrderStatus(@PathVariable Long id, @RequestBody OrderUpdateDTO.OrderUpdateDto orderUpdateDto) {
        try {
            return ResponseEntity.ok(orderService.updateOrderStatus(id, orderUpdateDto));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }
}