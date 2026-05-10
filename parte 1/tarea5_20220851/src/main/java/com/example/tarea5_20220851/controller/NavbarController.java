package com.example.tarea5_20220851.controller;
//import com.example.tarea5_20220851.repository.*;
import com.example.tarea5_20220851.entity.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/")
public class NavbarController {
    /*
        // Inyección de repositorios
        private final CustomerRepository customerRepository;
        private final ProductRepository productRepository;
        private final InvoiceRepository invoiceRepository;

        public NavbarController(CustomerRepository customerRepository, ProductRepository productRepository, InvoiceRepository invoiceRepository) {
            this.customerRepository = customerRepository;
            this.productRepository = productRepository;
            this.invoiceRepository = invoiceRepository;
        }
    */
    // ── Listado ───────────────────────────────────────────────────────────────
    @GetMapping("/inicio")
    public String inicio(Model model) {
        return "home";
    }
/*
    @GetMapping("/clientes")
    public String clientes(Model model) {
        List<Customer> clientes = customerRepository.findAll();
        model.addAttribute("clientes", clientes);
        return "clientes";
    }

    @GetMapping("/productos")
    public String productos(Model model) {
        List<Product> productos = productRepository.findAll();
        model.addAttribute("productos", productos);
        return "productos";
    }

    @GetMapping("/comprobantes")
    public String comprobantes(Model model) {
        List<Invoice> comprobantes = invoiceRepository.findAll();
        model.addAttribute("comprobantes", comprobantes);
        return "comprobantes";
    }
    /* ── Formulario Nuevo ─────────────────────────────────────────────────────
    @GetMapping("/nuevo")
    public String formularioNuevo(@ModelAttribute("libro") Libro libro, Model model) {
        model.addAttribute("autores", autorRepository.findAll());
        return "libros/formulario";
    }
    */
}

