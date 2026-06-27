package com.empresa.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.sistema.entity.Planilla;

public interface PlanillaRepository
        extends JpaRepository<Planilla, Long> {

}