package com.example.tarea5_20220851.controller;

import com.example.tarea5_20220851.entity.*;
import com.example.tarea5_20220851.repository.CustomerRepository;
import com.example.tarea5_20220851.repository.InvoiceDetailRepository;
import com.example.tarea5_20220851.repository.InvoiceRepository;
import com.example.tarea5_20220851.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/comprobantes")
public class InvoiceController {

    private final InvoiceRepository invoiceRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final InvoiceDetailRepository invoiceDetailRepository;

    public InvoiceController(InvoiceRepository invoiceRepository,
                             CustomerRepository customerRepository,
                             ProductRepository productRepository,
                             InvoiceDetailRepository invoiceDetailRepository) {
        this.invoiceRepository = invoiceRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.invoiceDetailRepository = invoiceDetailRepository;
    }

    // Listado de comprobantes
    @GetMapping("/")
    public String listarComprobantes(Model model) {
        List<InvoiceDTO> comprobantes = invoiceRepository.listarComprobantesConTotal();
        model.addAttribute("comprobantes", comprobantes);
        return "comprobantes";
    }


    // Nuevo comprobante
    @GetMapping("/nuevo")
    public String nuevoComprobante(Model model) {
        model.addAttribute("invoice", new Invoice());
        model.addAttribute("clientes", customerRepository.findAll());
        model.addAttribute("productos", productRepository.findAll());
        return "comprobante_form";
    }

    // Guardar comprobante
    @PostMapping("/guardar")
    public String guardarComprobante(@Valid @ModelAttribute("invoice") Invoice invoice,
                                     BindingResult bindingResult,
                                     @RequestParam("productoIds") List<Integer> productoIds,
                                     @RequestParam("cantidades") List<Integer> cantidades,
                                     Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("clientes", customerRepository.findAll());
            model.addAttribute("productos", productRepository.findAll());
            return "comprobante_form";
        }


        if (productoIds == null || productoIds.isEmpty()) {
            bindingResult.reject("productos", "Debe seleccionar al menos un producto");
            model.addAttribute("clientes", customerRepository.findAll());
            model.addAttribute("productos", productRepository.findAll());
            return "comprobante_form";
        }

        if (invoice.getDate() == null || invoice.getDate().isAfter(LocalDate.now())) {
            bindingResult.rejectValue("date", "error.invoice", "La fecha no puede ser futura");
            model.addAttribute("clientes", customerRepository.findAll());
            model.addAttribute("productos", productRepository.findAll());
            return "comprobante_form";
        }

        Customer cliente = customerRepository.findById(invoice.getCustomer().getCustomerId()).orElseThrow();
        invoice.setCustomer(cliente);

        if ("FACTURA".equals(invoice.getType()) && !"RUC".equals(cliente.getDocumentType())) {
            bindingResult.rejectValue("type", "error.invoice", "Factura solo clientes con RUC");
            model.addAttribute("clientes", customerRepository.findAll());
            model.addAttribute("productos", productRepository.findAll());
            return "comprobante_form";
        }
        if ("BOLETA".equals(invoice.getType()) && !"DNI".equals(cliente.getDocumentType())) {
            bindingResult.rejectValue("type", "error.invoice", "Boleta solo clientes con DNI");
            model.addAttribute("clientes", customerRepository.findAll());
            model.addAttribute("productos", productRepository.findAll());
            return "comprobante_form";
        }

        invoiceRepository.save(invoice);

        List<InvoiceDetail> detalles = new ArrayList<>();
        for (int i = 0; i < productoIds.size(); i++) {
            Product producto = productRepository.findById(productoIds.get(i)).orElseThrow();
            int cantidad = cantidades.get(i);

            if (cantidad <= 0 || cantidad > producto.getStock()) {
                bindingResult.reject("cantidad", "Cantidad inválida para producto: " + producto.getProductName());
                model.addAttribute("clientes", customerRepository.findAll());
                model.addAttribute("productos", productRepository.findAll());
                return "comprobante_form";
            }

            double subtotal = cantidad * producto.getPrice();

            InvoiceDetail detalle = new InvoiceDetail();
            detalle.setInvoice(invoice);
            detalle.setProduct(producto);
            detalle.setQuantity(cantidad);
            detalle.setPrice(producto.getPrice());
            detalle.setSubtotal(subtotal);

            detalles.add(detalle);

            producto.setStock(producto.getStock() - cantidad);
            productRepository.save(producto);
        }

        invoiceDetailRepository.saveAll(detalles);

        return "redirect:/comprobantes/";
    }



}
