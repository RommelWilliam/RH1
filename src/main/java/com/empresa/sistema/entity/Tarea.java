package com.empresa.sistema.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcion;

    private String empleadoAsignado;

    private LocalDate fecha;

    /*
        PENDIENTE
        FINALIZADA
    */
    private String estado;
}