package com.techlab.GestionProductosSB.dto.request.order;

import com.techlab.GestionProductosSB.dto.request.orderItem.OrderItemRequest;
import com.techlab.GestionProductosSB.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderUpdateRequest {

    private Long customerId;
    private List<OrderItemRequest> items;
    private OrderStatus status;
}
