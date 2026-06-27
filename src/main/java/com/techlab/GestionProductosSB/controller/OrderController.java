package com.techlab.GestionProductosSB.controller;

import com.techlab.GestionProductosSB.dto.request.order.OrderAddRequest;
import com.techlab.GestionProductosSB.dto.request.order.OrderPatchRequest;
import com.techlab.GestionProductosSB.dto.request.order.OrderUpdateRequest;
import com.techlab.GestionProductosSB.dto.response.order.OrderResponse;
import com.techlab.GestionProductosSB.mapper.OrderMapper;
import com.techlab.GestionProductosSB.model.Order;
import com.techlab.GestionProductosSB.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
@Tag(name = "Ordenes", description = "CRUD de Ordenes")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderMapper orderMapper;

    @GetMapping
    public ResponseEntity<List<Order>> findAllOrders() {
        return new ResponseEntity<>(orderService.findAllOrders(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<OrderResponse> findOrderById(@PathVariable Long id) {
        return new ResponseEntity<>(orderMapper.toResponse(orderService.findOrderById(id)), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Order> addOrder(@RequestBody OrderAddRequest request) {
        return new ResponseEntity<>(orderService.addOrder(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @RequestBody OrderUpdateRequest request) {
        return new ResponseEntity<>(orderService.updateOrder(id, request), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<Order> patchOrder(@PathVariable Long id, @RequestBody OrderPatchRequest request) {
        return new ResponseEntity<>(orderService.patchOrder(id, request), HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<List<Order>> deleteAll() {
        return new ResponseEntity<>(orderService.deleteAll(), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<Optional<Order>> deleteById(@PathVariable Long id) {
        return new ResponseEntity<>(orderService.deleteByID(id), HttpStatus.OK);
    }
}
