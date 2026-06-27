package com.empresa.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.sistema.entity.Incapacidad;

public interface IncapacidadRepository
        extends JpaRepository<Incapacidad, Long> {

}