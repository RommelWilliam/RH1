package com.empresa.sistema.controller;

import com.empresa.sistema.entity.Empleado;
import com.empresa.sistema.repository.EmpleadoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmpleadoGestionController {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @GetMapping("/jefe/empleados")
    public String listar(Model model) {

        model.addAttribute(
                "empleados",
                empleadoRepository.findAll());

        return "jefe/empleados";
    }

    @GetMapping("/jefe/empleados/nuevo")
    public String nuevo(Model model) {

        model.addAttribute(
                "empleado",
                new Empleado());

        return "jefe/empleado-form";
    }

    @PostMapping("/jefe/empleados/guardar")
    public String guardar(@ModelAttribute Empleado empleado) {

        empleadoRepository.save(empleado);

        return "redirect:/jefe/empleados";
    }

    @GetMapping("/jefe/empleados/editar/{id}")
    public String editar(
            @PathVariable Long id,
            Model model) {

        Empleado empleado =
                empleadoRepository.findById(id).orElse(null);

        model.addAttribute("empleado", empleado);

        return "jefe/empleado-form";
    }

    @GetMapping("/jefe/empleados/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        empleadoRepository.deleteById(id);

        return "redirect:/jefe/empleados";
    }
}