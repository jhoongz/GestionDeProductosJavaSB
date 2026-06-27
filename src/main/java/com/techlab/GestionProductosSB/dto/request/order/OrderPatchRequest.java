package com.techlab.GestionProductosSB.dto.request.order;

import com.techlab.GestionProductosSB.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderPatchRequest {

    private OrderStatus status;
}
