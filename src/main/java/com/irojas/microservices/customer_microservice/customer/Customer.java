package com.irojas.microservices.customer_microservice.customer;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Document
public class Customer {

    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private Integer caloriasPorDia;
    private Integer duracionEnDias;
    private String userId;
    private String status;
}

//Es el modelo que represnta un plan dentro de mongoDB.