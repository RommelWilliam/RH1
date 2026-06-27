package com.empresa.sistema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class JefeController {

    @GetMapping("/jefe/home")
    public String homeJefe() {
        return "jefe/home";
    }
}