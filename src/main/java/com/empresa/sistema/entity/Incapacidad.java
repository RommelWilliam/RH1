package com.empresa.sistema.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Incapacidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreEmpleado;

    private String dui;

    private LocalDate fechaInicio;

    private LocalDate fechaFin;
}