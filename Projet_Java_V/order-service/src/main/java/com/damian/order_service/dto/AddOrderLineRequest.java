package com.damian.order_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AddOrderLineRequest {
    private Long productId;
    private Integer quantity;
    private String unitPrice;
}
