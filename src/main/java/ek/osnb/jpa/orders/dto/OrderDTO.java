package ek.osnb.jpa.orders.dto;

import java.time.LocalDate;
import java.util.List;

public class OrderDTO {
    public record OrderDto(Long id, LocalDate orderDate, String status, List<OrderLineDTO.OrderLineDto> orderLines) {
    }
}
