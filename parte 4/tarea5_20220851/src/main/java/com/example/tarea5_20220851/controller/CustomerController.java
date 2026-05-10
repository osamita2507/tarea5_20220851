package com.example.tarea5_20220851.controller;

import com.example.tarea5_20220851.entity.Customer;
import com.example.tarea5_20220851.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clientes")
public class CustomerController {

    // Inyeccion
    private final CustomerRepository customerRepository;
    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Listado
    @GetMapping("/")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", customerRepository.findAll());
        return "clientes";
    }

    // Nuevo cliente
    @GetMapping("/nuevo")
    public String nuevoCliente(@ModelAttribute("customer") Customer customer) {
        return "cliente_form";
    }

    // Editar cliente
    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable("id") Integer id, Model model) {
        Customer cliente = customerRepository.findById(id).orElseThrow();
        model.addAttribute("customer", cliente);
        return "cliente_form";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@Valid @ModelAttribute("customer") Customer customer,
                                 BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "cliente_form";
        }

        // Validación de documento único y permitir si es el mismo cliente
        Customer existente = customerRepository.findByDocument(customer.getDocument());
        if (existente != null && !existente.getCustomerId().equals(customer.getCustomerId())) {
            bindingResult.rejectValue("document", "error.customer",
                    "El documento ya existe");
            return "cliente_form";
        }

        customerRepository.save(customer);
        return "redirect:/clientes/";
    }


    // Eliminar cliente
    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") Integer id) {
        customerRepository.deleteById(id);
        return "redirect:/clientes/";
    }
}
