package ek.osnb.jpa.orders.dto;

public class OrderLineDTO {
    public record OrderLineDto(Long id, double unitPrice, int quantity, String product) {
    }
}
