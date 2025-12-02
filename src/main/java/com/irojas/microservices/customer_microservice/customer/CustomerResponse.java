package com.irojas.microservices.customer_microservice.customer;

import lombok.Builder;

@Builder
public record CustomerResponse(
    String id,
    String nombre,
    String descripcion,
    Integer caloriasPorDia,
    Integer duracionEnDias,
    String userId,
    String status
) { }

//Clase que representa la respuesta de un cliente.