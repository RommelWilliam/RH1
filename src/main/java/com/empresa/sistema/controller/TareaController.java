package com.empresa.sistema.controller;

import com.empresa.sistema.entity.Tarea;
import com.empresa.sistema.repository.TareaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class TareaController {

    @Autowired
    private TareaRepository tareaRepository;

    @GetMapping("/jefe/tareas")
    public String listarTareas(Model model) {

        model.addAttribute("tareas", tareaRepository.findAll());

        return "jefe/tareas";
    }

    @PostMapping("/jefe/tareas/guardar")
    public String guardarTarea(
            @RequestParam String descripcion,
            @RequestParam String empleadoAsignado) {

        Tarea tarea = new Tarea();

        tarea.setDescripcion(descripcion);
        tarea.setEmpleadoAsignado(empleadoAsignado);
        tarea.setFecha(LocalDate.now());
        tarea.setEstado("PENDIENTE");

        tareaRepository.save(tarea);

        return "redirect:/jefe/tareas";
    }

    @GetMapping("/empleado/tareas")
    public String tareasEmpleado(Model model) {

        model.addAttribute("tareas", tareaRepository.findAll());

        return "empleado/tareas";
    }

    @GetMapping("/tarea/finalizar/{id}")
    public String finalizar(@PathVariable Long id) {

        Tarea tarea = tareaRepository.findById(id).orElse(null);

        if (tarea != null) {
            tarea.setEstado("FINALIZADA");
            tareaRepository.save(tarea);
        }

        return "redirect:/empleado/tareas";
    }
}