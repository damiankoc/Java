package com.damian.order_service.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class OrderDto {
    private Long id;
    private Long clientId;
    private LocalDateTime date;
    private String status;
    private BigDecimal totalAmount;
    private List<OrderLineDto> lines;
}
