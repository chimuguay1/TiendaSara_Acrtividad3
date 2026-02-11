package com.actividad3.tiendasara.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.actividad3.tiendasara.models.CategoriaDTO;
import com.actividad3.tiendasara.models.MarcaDTO;
import com.actividad3.tiendasara.models.ProductoDTO;
import com.actividad3.tiendasara.services.CategoriaService;
import com.actividad3.tiendasara.services.MarcaService;
import com.actividad3.tiendasara.services.ProductoService;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService productoService;
    private final CategoriaService categoriaService;
    private final MarcaService marcaService;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService, MarcaService marcaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
        this.marcaService = marcaService;
    }

    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "producto/list";
    }

    @GetMapping("/nuevo")
    public String nuevoProducto(Model model) {
        ProductoDTO producto = new ProductoDTO();
        producto.setCategoria(new CategoriaDTO());
        producto.setMarca(new MarcaDTO());
        model.addAttribute("producto", producto);
        cargarListas(model);
        return "producto/form";
    }

    @PostMapping
    public String crearProducto(@ModelAttribute("producto") ProductoDTO producto) {
        productoService.crear(producto);
        return "redirect:/productos";
    }

    @GetMapping("/editar/{id}")
    public String editarProducto(@PathVariable Long id, Model model) {
        ProductoDTO producto = productoService.buscarPorId(id);
        if (producto.getCategoria() == null) {
            producto.setCategoria(new CategoriaDTO());
        }
        if (producto.getMarca() == null) {
            producto.setMarca(new MarcaDTO());
        }
        model.addAttribute("producto", producto);
        cargarListas(model);
        return "producto/form";
    }

    @PostMapping("/{id}")
    public String actualizarProducto(@PathVariable Long id, @ModelAttribute("producto") ProductoDTO producto) {
        productoService.actualizar(id, producto);
        return "redirect:/productos";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarProducto(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }

    private void cargarListas(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("marcas", marcaService.listar());
    }
}
