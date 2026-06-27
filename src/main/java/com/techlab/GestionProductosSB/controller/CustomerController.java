package com.techlab.GestionProductosSB.controller;

import com.techlab.GestionProductosSB.dto.request.customer.CustomerAddRequest;
import com.techlab.GestionProductosSB.dto.request.customer.CustomerPatchRequest;
import com.techlab.GestionProductosSB.dto.request.customer.CustomerUpdateRequest;
import com.techlab.GestionProductosSB.dto.response.customer.CustomerPatchByIDResponse;
import com.techlab.GestionProductosSB.dto.response.customer.CustomerResponse;
import com.techlab.GestionProductosSB.dto.response.customer.CustomerSaveResponse;
import com.techlab.GestionProductosSB.dto.response.customer.CustomerUpdateByIDResponse;
import com.techlab.GestionProductosSB.mapper.CustomerMapper;
import com.techlab.GestionProductosSB.model.Customer;
import com.techlab.GestionProductosSB.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customer")
@Tag(name = "Clientes", description = "CRUD de Clientes")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerMapper customerMapper;

    @GetMapping public ResponseEntity<List<Customer>> findAllCustomers() {
        return new ResponseEntity<>(customerService.findAllCustomers(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<CustomerResponse> findCustomerById(@PathVariable Long id) {
        return new ResponseEntity<>( customerMapper.toCustomerResponse(
                customerService.findCustomerById(id) ), HttpStatus.OK );
    }

    @PostMapping
    public ResponseEntity<CustomerSaveResponse> addCustomer(@RequestBody CustomerAddRequest request ) {
        Customer newCustomer = customerService.addCustomer(request);
        return new ResponseEntity<>( customerMapper.toSaveCustomerResponse(newCustomer), HttpStatus.CREATED );
    }

    @PutMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<CustomerUpdateByIDResponse> updateCustomerById(@PathVariable Long id, @RequestBody CustomerUpdateRequest request ) {
        Customer updatedCustomer = customerService.updateCustomer(id, request);
        return new ResponseEntity<>( customerMapper.toUpdateResponse(updatedCustomer), HttpStatus.OK );

    }

    @PatchMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<CustomerPatchByIDResponse> patchCustomerById(@PathVariable Long id, @RequestBody CustomerPatchRequest request ) {
        Customer patchedCustomer = customerService.patchCustomer(id, request);
        return new ResponseEntity<>( customerMapper.toPatchResponse(patchedCustomer), HttpStatus.OK );
    }

    @DeleteMapping
    public ResponseEntity<List<Customer>> deleteAllCustomers() {
        return new ResponseEntity<>( customerService.deleteAll(), HttpStatus.OK );
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ResponseEntity<Optional<Customer>> deleteCustomerById(@PathVariable Long id ) {
        return new ResponseEntity<>( customerService.deleteByID(id), HttpStatus.OK );
    }
}
