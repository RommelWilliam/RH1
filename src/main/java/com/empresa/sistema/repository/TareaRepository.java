package com.empresa.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.sistema.entity.Tarea;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

}