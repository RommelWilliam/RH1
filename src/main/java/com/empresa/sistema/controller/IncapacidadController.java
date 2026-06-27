package com.empresa.sistema.controller;

import com.empresa.sistema.entity.Incapacidad;
import com.empresa.sistema.repository.IncapacidadRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IncapacidadController {

    @Autowired
    private IncapacidadRepository incapacidadRepository;

    @GetMapping("/jefe/incapacidades")
    public String listar(Model model) {

        model.addAttribute(
                "incapacidades",
                incapacidadRepository.findAll());

        return "jefe/incapacidades";
    }

    @PostMapping("/jefe/incapacidades/guardar")
    public String guardar(

            @RequestParam String nombreEmpleado,
            @RequestParam String dui,
            @RequestParam String fechaInicio,
            @RequestParam String fechaFin) {

        Incapacidad incapacidad = new Incapacidad();

        incapacidad.setNombreEmpleado(nombreEmpleado);
        incapacidad.setDui(dui);

        incapacidad.setFechaInicio(
                java.time.LocalDate.parse(fechaInicio));

        incapacidad.setFechaFin(
                java.time.LocalDate.parse(fechaFin));

        incapacidadRepository.save(incapacidad);

        return "redirect:/jefe/incapacidades";
    }
}