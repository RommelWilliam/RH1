package com.empresa.sistema.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Planilla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreEmpleado;

    private String dui;

    private Double salarioBase;

    private Double afp;

    private Double isss;

    private Double renta;

    private Double totalDescuentos;

    private Double salarioNeto;
}