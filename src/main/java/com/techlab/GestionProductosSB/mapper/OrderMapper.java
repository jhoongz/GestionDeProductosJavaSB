package com.techlab.GestionProductosSB.mapper;

import com.techlab.GestionProductosSB.dto.request.order.OrderAddRequest;
import com.techlab.GestionProductosSB.dto.request.order.OrderPatchRequest;
import com.techlab.GestionProductosSB.dto.request.order.OrderUpdateRequest;
import com.techlab.GestionProductosSB.dto.response.order.OrderResponse;
import com.techlab.GestionProductosSB.dto.response.orderItem.OrderItemResponse;
import com.techlab.GestionProductosSB.model.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {

        return OrderResponse.builder()
                .id(order.getId())
                .orderDate(order.getOrderDate())
                .status(order.getStatus())
                .total(order.getTotal())
                .customerId(order.getCustomer().getId())
                .customerName(order.getCustomer().getFirstName() + " " + order.getCustomer().getLastName())
                .items(order.getOrderItems().stream().map(item ->
                        OrderItemResponse.builder()
                                .id(item.getId())
                                .productId(item.getProduct().getId())
                                .productName(item.getProduct().getName())
                                .quantity(item.getQuantity())
                                .unitPrice(item.getUnitPrice())
                                .subtotal(item.getSubtotal())
                                .build()
                ).toList())
                .build();
    }

    public Order toOrder(OrderAddRequest request) {

        Order order = Order.builder()
                .orderDate(LocalDate.now())
                .status(OrderStatus.PENDING)
                .build();

        List<OrderItem> items = request.getItems().stream().map(itemReq -> {
            double subtotal = itemReq.getQuantity() * itemReq.getUnitPrice();
            return OrderItem.builder()
                    .quantity(itemReq.getQuantity())
                    .unitPrice(itemReq.getUnitPrice())
                    .subtotal(subtotal)
                    .build();

        }).toList();

        order.setOrderItems(items);
        double total = items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();

        order.setTotal(total);
        return order;
    }

    public void updateOrder(Order order, OrderUpdateRequest request) {

        if (request.getStatus() != null) {
            order.setStatus(request.getStatus());
        }
    }

    public void patchOrder(Order order, OrderPatchRequest request) {

        if (request.getStatus() != null) {
            order.setStatus(request.getStatus());
        }
    }
}