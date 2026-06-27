package com.techlab.GestionProductosSB.dto.request.order;

import com.techlab.GestionProductosSB.dto.request.orderItem.OrderItemRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderAddRequest {

    private Long customerId;
    private List<OrderItemRequest> items;
}
