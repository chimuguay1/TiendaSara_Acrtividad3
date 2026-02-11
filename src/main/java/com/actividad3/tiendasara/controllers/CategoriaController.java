package com.actividad3.tiendasara.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.actividad3.tiendasara.models.CategoriaDTO;
import com.actividad3.tiendasara.services.CategoriaService;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        return "categoria/list";
    }

    @GetMapping("/nueva")
    public String nuevaCategoria(Model model) {
        model.addAttribute("categoria", new CategoriaDTO());
        return "categoria/form";
    }

    @PostMapping
    public String crearCategoria(@ModelAttribute("categoria") CategoriaDTO categoria) {
        categoriaService.crear(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editarCategoria(@PathVariable Long id, Model model) {
        CategoriaDTO categoria = categoriaService.buscarPorId(id);
        model.addAttribute("categoria", categoria);
        return "categoria/form";
    }

    @PostMapping("/{id}")
    public String actualizarCategoria(@PathVariable Long id, @ModelAttribute("categoria") CategoriaDTO categoria) {
        categoriaService.actualizar(id, categoria);
        return "redirect:/categorias";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarCategoria(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return "redirect:/categorias";
    }
}
