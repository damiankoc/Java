package com.damian.order_service.dto;

import lombok.*;
import java.math.BigDecimal;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class OrderLineDto {
    private Long id;
    private Long productId;
    private Integer quantity;
    private BigDecimal unitPrice;
}
