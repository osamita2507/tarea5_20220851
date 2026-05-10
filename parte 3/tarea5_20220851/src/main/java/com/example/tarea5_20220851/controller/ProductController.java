package com.example.tarea5_20220851.controller;

import com.example.tarea5_20220851.entity.Product;
import com.example.tarea5_20220851.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Listado
    @GetMapping("/")
    public String listarProductos(Model model) {
        model.addAttribute("productos", productRepository.findAll());
        return "productos";
    }

    // Nuevo producto
    @GetMapping("/nuevo")
    public String nuevoProducto(@ModelAttribute("product") Product product) {
        return "producto_form";
    }

    // Editar producto
    @GetMapping("/editar/{id}")
    public String editarProducto(@PathVariable("id") Integer id, Model model) {
        Product producto = productRepository.findById(id).orElseThrow();
        model.addAttribute("product", producto);
        return "producto_form";
    }

    // Guardar producto (crear/editar)
    @PostMapping("/guardar")
    public String guardarProducto(@Valid @ModelAttribute("product") Product product,
                                  BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "producto_form";
        }

        Product existente = productRepository.findByProductName(product.getProductName());
        if (existente != null && !existente.getProductId().equals(product.getProductId())) {
            bindingResult.rejectValue("productName", "error.product",
                    "El nombre ya existe");
            return "producto_form";
        }

        productRepository.save(product);
        return "redirect:/productos/";
    }


    // Eliminar producto
    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable("id") Integer id) {
        productRepository.deleteById(id);
        return "redirect:/productos/";
    }
}
