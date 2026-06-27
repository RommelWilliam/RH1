package com.empresa.sistema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EmpleadoController {

    @GetMapping("/empleado/home")
    public String homeEmpleado() {
        return "empleado/home";
    }
}