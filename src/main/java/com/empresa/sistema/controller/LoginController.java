package com.empresa.sistema.controller;

import com.empresa.sistema.entity.Usuario;
import com.empresa.sistema.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

        @GetMapping("/")
        public String inicio() {
            return "index";
        }

        @GetMapping("/login")
        public String login() {
            return "login";
        }

    @PostMapping("/login")
    public String validarLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        Usuario usuario = usuarioRepository
                .findByUsername(username)
                .orElse(null);

        if (usuario == null) {

            model.addAttribute("error", "Usuario no existe");
            return "login";
        }

        if (!usuario.getPassword().equals(password)) {

            model.addAttribute("error", "Contraseña incorrecta");
            return "login";
        }

        if (usuario.getRol() == 1) {
            return "redirect:/jefe/home";
        }

        return "redirect:/empleado/home";
    }
}