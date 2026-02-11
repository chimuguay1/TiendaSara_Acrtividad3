package com.actividad3.tiendasara.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.actividad3.tiendasara.models.CarritoDTO;
import com.actividad3.tiendasara.models.CarritoDetalleDTO;
import com.actividad3.tiendasara.models.ProductoDTO;
import com.actividad3.tiendasara.services.CarritoDetalleService;
import com.actividad3.tiendasara.services.CarritoService;
import com.actividad3.tiendasara.services.ProductoService;

@Controller
@RequestMapping("/carritos-detalle")
public class CarritoDetalleController {
    private final CarritoDetalleService carritoDetalleService;
    private final CarritoService carritoService;
    private final ProductoService productoService;

    public CarritoDetalleController(CarritoDetalleService carritoDetalleService, CarritoService carritoService, ProductoService productoService) {
        this.carritoDetalleService = carritoDetalleService;
        this.carritoService = carritoService;
        this.productoService = productoService;
    }

    @GetMapping
    public String listarDetalles(Model model) {
        model.addAttribute("detalles", carritoDetalleService.listar());
        return "carritodetalle/list";
    }

    @GetMapping("/nuevo")
    public String nuevoDetalle(Model model) {
        CarritoDetalleDTO detalle = new CarritoDetalleDTO();
        detalle.setCarrito(new CarritoDTO());
        detalle.setProducto(new ProductoDTO());
        model.addAttribute("detalle", detalle);
        cargarListas(model);
        return "carritodetalle/form";
    }

    @PostMapping
    public String crearDetalle(@ModelAttribute("detalle") CarritoDetalleDTO detalle) {
        carritoDetalleService.crear(detalle);
        return "redirect:/carritos-detalle";
    }

    @GetMapping("/editar/{id}")
    public String editarDetalle(@PathVariable Long id, Model model) {
        CarritoDetalleDTO detalle = carritoDetalleService.buscarPorId(id);
        if (detalle.getCarrito() == null) {
            detalle.setCarrito(new CarritoDTO());
        }
        if (detalle.getProducto() == null) {
            detalle.setProducto(new ProductoDTO());
        }
        model.addAttribute("detalle", detalle);
        cargarListas(model);
        return "carritodetalle/form";
    }

    @PostMapping("/{id}")
    public String actualizarDetalle(@PathVariable Long id, @ModelAttribute("detalle") CarritoDetalleDTO detalle) {
        carritoDetalleService.actualizar(id, detalle);
        return "redirect:/carritos-detalle";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarDetalle(@PathVariable Long id) {
        carritoDetalleService.eliminar(id);
        return "redirect:/carritos-detalle";
    }

    private void cargarListas(Model model) {
        model.addAttribute("carritos", carritoService.listar());
        model.addAttribute("productos", productoService.listar());
    }
}
