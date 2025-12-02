package com.irojas.microservices.customer_microservice.customer;

import org.springframework.stereotype.Service;
//Clase que mapea entre Customer, CustomerRequest y CustomerResponse.
@Service
public class CustomerMapper {

    public Customer toCustomer(CustomerRequest request) {
        return Customer.builder()
                .id(request.id())
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .caloriasPorDia(request.caloriasPorDia())
                .duracionEnDias(request.duracionEnDias())
                .userId(request.userId())
                .status(request.status())
                .build();
    }

    public CustomerResponse toCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .nombre(customer.getNombre())
                .descripcion(customer.getDescripcion())
                .caloriasPorDia(customer.getCaloriasPorDia())
                .duracionEnDias(customer.getDuracionEnDias())
                .userId(customer.getUserId())
                .status(customer.getStatus())
                .build();
    }
}
