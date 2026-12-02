package com.terrabovino.backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaController {

    @GetMapping({"/", "/PagPrincipal.html"})
    public String inicio() {
        return "PagPrincipal";
    }

    @GetMapping({"/login", "/login.html"})
    public String login() {
        return "login";
    }

    @GetMapping({"/registro", "/registro.html"})
    public String registro() {
        return "registro";
    }

    @GetMapping("/recuperacion_cuenta.html")
    public String recuperar() {
        return "recuperacion_cuenta";
    }

    @GetMapping("/seleccion-rol.html")
    public String seleccionRol() {
        return "seleccion-rol";
    }

    @GetMapping("/mi-ganado/listado-bovinos.html")
    public String bovinos() {
        return "mi-ganado/listado-bovinos";
    }
}