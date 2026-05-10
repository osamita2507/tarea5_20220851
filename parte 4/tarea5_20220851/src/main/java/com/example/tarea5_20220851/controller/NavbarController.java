package com.example.tarea5_20220851.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/")
public class NavbarController {

    @GetMapping
    public String inicio(Model model) {
        return "home";
    }

    @GetMapping("/clientes")
    public String clientes(Model model) {
        return "clientes";
    }
    @GetMapping("/productos")
    public String productos(Model model) {
        return "productos";
    }

    @GetMapping("/comprobantes")
    public String comprobantes(Model model) {
        return "comprobantes";
    }
}

