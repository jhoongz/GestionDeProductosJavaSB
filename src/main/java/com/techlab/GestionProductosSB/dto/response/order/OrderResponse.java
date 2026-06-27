package com.techlab.GestionProductosSB.dto.response.order;

import com.techlab.GestionProductosSB.dto.response.orderItem.OrderItemResponse;
import com.techlab.GestionProductosSB.model.OrderStatus;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private LocalDate orderDate;
    private OrderStatus status;
    private Double total;

    private Long customerId;
    private String customerName;

    private List<OrderItemResponse> items;
}
