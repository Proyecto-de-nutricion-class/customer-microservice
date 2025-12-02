package com.irojas.microservices.customer_microservice.customer;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {
    //Servicio que maneja la lógica de negocio para los clientes.
    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public String saveCustomer(CustomerRequest request) {
        var plan = repository.save(mapper.toCustomer(request));
        return plan.getId();
    }

    public CustomerResponse getCustomerById(String id) {
        return repository
            .findById(id)
            .map(mapper::toCustomerResponse)
            .orElseThrow();
    }

    public List<CustomerResponse> getCustomers() {
        return repository
            .findAll()
            .stream()
            .map(mapper::toCustomerResponse)
            .toList();
    }

    public void deleteCustomerById(String id) {
        repository.findById(id).orElseThrow();
        repository.deleteById(id);
    }
}
