package com.techlab.GestionProductosSB.service;

import com.techlab.GestionProductosSB.dto.request.order.OrderAddRequest;
import com.techlab.GestionProductosSB.dto.request.order.OrderPatchRequest;
import com.techlab.GestionProductosSB.dto.request.order.OrderUpdateRequest;
import com.techlab.GestionProductosSB.dto.request.orderItem.OrderItemRequest;
import com.techlab.GestionProductosSB.exception.CustomerNotFoundException;
import com.techlab.GestionProductosSB.exception.InvalidRequestException;
import com.techlab.GestionProductosSB.exception.OrderNotFoundException;
import com.techlab.GestionProductosSB.exception.ProductNotFoundException;
import com.techlab.GestionProductosSB.mapper.OrderMapper;
import com.techlab.GestionProductosSB.model.Customer;
import com.techlab.GestionProductosSB.model.Order;
import com.techlab.GestionProductosSB.model.OrderItem;
import com.techlab.GestionProductosSB.model.Product;
import com.techlab.GestionProductosSB.repository.CustomerRepository;
import com.techlab.GestionProductosSB.repository.OrderRepository;
import com.techlab.GestionProductosSB.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<Order> findAllOrders() {
        return orderRepository.findAll();
    }

    public Order findOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() ->
                new OrderNotFoundException("Orden ID: " + id + " no encontrada"));
    }

    public Order addOrder(OrderAddRequest request) {

        if(request.getItems() == null || request.getItems().isEmpty()){
            throw new InvalidRequestException("La orden debe contener al menos un producto");
        }

        Order order = orderMapper.toOrder(request);
        Customer customer = customerRepository.findById(request.getCustomerId()).orElseThrow(() ->
                new CustomerNotFoundException("Cliente ID: " + request.getCustomerId() + " no encontrado"));
        order.setCustomer(customer);

        for (int i = 0; i < order.getOrderItems().size(); i++) {

            OrderItem item = order.getOrderItems().get(i);
            OrderItemRequest reqItem = request.getItems().get(i);

            Product product = productRepository.findById(reqItem.getProductId()).orElseThrow(() ->
                    new ProductNotFoundException("Producto ID: " + reqItem.getProductId() + " no encontrado"));

            item.setProduct(product);
            item.setOrder(order);
        }

        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, OrderUpdateRequest request) {

        Order order = orderRepository.findById(id).orElseThrow(() ->
                new OrderNotFoundException("Orden ID: " + id + " no encontrado"));

        orderMapper.updateOrder(order, request);

        if (request.getCustomerId() != null) {
            Customer customer = customerRepository.findById(request.getCustomerId()).orElseThrow(() ->
                    new CustomerNotFoundException("Cliente ID: " + request.getCustomerId() + " no encontrado"));
            order.setCustomer(customer);
        }

        if (request.getItems() != null) {

            if (request.getItems().isEmpty()) {
                throw new InvalidRequestException(
                        "La orden debe contener al menos un producto");
            }

            order.getOrderItems().clear();

            List<OrderItem> items = request.getItems().stream().map(
                    itemReq -> {
                        double subtotal = itemReq.getQuantity() * itemReq.getUnitPrice();
                        return OrderItem.builder()
                                .quantity(itemReq.getQuantity())
                                .unitPrice(itemReq.getUnitPrice())
                                .subtotal(subtotal)
                                .order(order)
                                .build();
                    }).toList();

            order.setOrderItems(items);

            for (int i = 0; i < order.getOrderItems().size(); i++) {

                OrderItem item = order.getOrderItems().get(i);
                OrderItemRequest reqItem = request.getItems().get(i);

                Product product = productRepository.findById(reqItem.getProductId()).orElseThrow(() ->
                        new ProductNotFoundException("Producto ID: " + reqItem.getProductId() + " no encontrado"));

                item.setProduct(product);
            }

            double total = order.getOrderItems()
                    .stream()
                    .mapToDouble(OrderItem::getSubtotal)
                    .sum();

            order.setTotal(total);
        }

        return orderRepository.save(order);
    }

    public Order patchOrder(Long id, OrderPatchRequest request) {

        Order order = orderRepository.findById(id).orElseThrow(() ->
                new OrderNotFoundException("Orden ID: " + id + " no encontrado"));
        orderMapper.patchOrder(order, request);
        return orderRepository.save(order);
    }

    public List<Order> deleteAll() {
        orderRepository.deleteAll();
        return orderRepository.findAll();
    }

    public Optional<Order> deleteByID(Long id) {
        orderRepository.deleteById(id);
        return orderRepository.findById(id);
    }
}
