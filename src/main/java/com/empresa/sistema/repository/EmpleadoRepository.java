package com.empresa.sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.empresa.sistema.entity.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

}