package com.techlab.GestionProductosSB.service;

import com.techlab.GestionProductosSB.dto.request.customer.CustomerAddRequest;
import com.techlab.GestionProductosSB.dto.request.customer.CustomerPatchRequest;
import com.techlab.GestionProductosSB.dto.request.customer.CustomerUpdateRequest;
import com.techlab.GestionProductosSB.exception.CustomerNotFoundException;
import com.techlab.GestionProductosSB.mapper.CustomerMapper;
import com.techlab.GestionProductosSB.model.Customer;
import com.techlab.GestionProductosSB.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerMapper customerMapper;

    public List<Customer> findAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer findCustomerById(Long id) {
        return customerRepository.findById(id).orElseThrow(() ->
                new CustomerNotFoundException("Cliente ID: " + id + " no encontrado"));
    }

    public Customer addCustomer(CustomerAddRequest request) {
        Customer newCustomer = customerMapper.toCustomer(request);
        newCustomer = customerRepository.save(newCustomer);
        return newCustomer;
    }

    public Customer updateCustomer(Long id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id).orElseThrow(() ->
                new CustomerNotFoundException("Cliente ID: " + id + " no encontrado"));
        customerMapper.updateCustomer(customer, request);
        return customerRepository.save(customer);
    }

    public Customer patchCustomer(Long id, CustomerPatchRequest request) {
        Customer customer = customerRepository.findById(id).orElseThrow(() ->
                new CustomerNotFoundException("Cliente ID: " + id + " no encontrado"));
        customerMapper.patchCustomer(customer, request);
        return customerRepository.save(customer);
    }

    public List<Customer> deleteAll() {
        customerRepository.deleteAll();
        return customerRepository.findAll();
    }

    public Optional<Customer> deleteByID(Long id) {
        customerRepository.deleteById(id);
        return customerRepository.findById(id);
    }
}
