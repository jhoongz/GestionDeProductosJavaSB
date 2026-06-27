package com.techlab.GestionProductosSB.dto.request.orderItem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemRequest {

    private Long productId;
    private Integer quantity;
    private Double unitPrice;
}
