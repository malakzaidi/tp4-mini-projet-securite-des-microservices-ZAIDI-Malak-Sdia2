package org.security.orderservice.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.security.orderservice.enums.OrderStatus;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private String orderNumber;

    @NotBlank(message = "Customer ID is required")
    private String customerId;
    private OrderStatus orderStatus;

    private org.security.orderservice.enums.OrderStatus status;
    private BigDecimal totalAmount;

    @NotEmpty(message = "Order must have at least one item")
    private List<OrderItemDTO> items;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
