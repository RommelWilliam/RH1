package com.empresa.sistema.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    /*
        1 = JEFE
        2 = EMPLEADO
    */
    private Integer rol;
}