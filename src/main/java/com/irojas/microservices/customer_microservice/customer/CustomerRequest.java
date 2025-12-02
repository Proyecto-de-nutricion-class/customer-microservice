package com.irojas.microservices.customer_microservice.customer;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
//Clase que representa la solicitud de creación o actualización de un cliente.
public record CustomerRequest(
    String id,

    @NotNull(message = "El nombre es obligatorio")
    String nombre,

    @NotNull(message = "La descripción es obligatoria")
    String descripcion,

    @Positive(message = "Las calorías por día deben ser positivas")
    Integer caloriasPorDia,

    @Positive(message = "La duración en días debe ser positiva")
    Integer duracionEnDias,

    @NotNull(message = "El userId es obligatorio")
    String userId,

    @NotNull(message = "El status es obligatorio")
    String status
) { }
