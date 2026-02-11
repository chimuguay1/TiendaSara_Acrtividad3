package com.actividad3.tiendasara.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.actividad3.tiendasara.models.CarritoDTO;
import com.actividad3.tiendasara.services.CarritoService;

@Controller
@RequestMapping("/carritos")
public class CarritoController {
    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public String listarCarritos(Model model) {
        model.addAttribute("carritos", carritoService.listar());
        return "carrito/list";
    }

    @GetMapping("/nuevo")
    public String nuevoCarrito(Model model) {
        model.addAttribute("carrito", new CarritoDTO());
        return "carrito/form";
    }

    @PostMapping
    public String crearCarrito(@ModelAttribute("carrito") CarritoDTO carrito) {
        carritoService.crear(carrito);
        return "redirect:/carritos";
    }

    @GetMapping("/editar/{id}")
    public String editarCarrito(@PathVariable Long id, Model model) {
        CarritoDTO carrito = carritoService.buscarPorId(id);
        model.addAttribute("carrito", carrito);
        return "carrito/form";
    }

    @PostMapping("/{id}")
    public String actualizarCarrito(@PathVariable Long id, @ModelAttribute("carrito") CarritoDTO carrito) {
        carritoService.actualizar(id, carrito);
        return "redirect:/carritos";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarCarrito(@PathVariable Long id) {
        carritoService.eliminar(id);
        return "redirect:/carritos";
    }
}
