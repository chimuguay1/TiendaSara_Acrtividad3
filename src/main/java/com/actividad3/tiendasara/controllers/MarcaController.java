package com.actividad3.tiendasara.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.actividad3.tiendasara.models.MarcaDTO;
import com.actividad3.tiendasara.services.MarcaService;

@Controller
@RequestMapping("/marcas")
public class MarcaController {
    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public String listarMarcas(Model model) {
        model.addAttribute("marcas", marcaService.listar());
        return "marca/list";
    }

    @GetMapping("/nueva")
    public String nuevaMarca(Model model) {
        model.addAttribute("marca", new MarcaDTO());
        return "marca/form";
    }

    @PostMapping
    public String crearMarca(@ModelAttribute("marca") MarcaDTO marca) {
        marcaService.crear(marca);
        return "redirect:/marcas";
    }

    @GetMapping("/editar/{id}")
    public String editarMarca(@PathVariable Long id, Model model) {
        MarcaDTO marca = marcaService.buscarPorId(id);
        model.addAttribute("marca", marca);
        return "marca/form";
    }

    @PostMapping("/{id}")
    public String actualizarMarca(@PathVariable Long id, @ModelAttribute("marca") MarcaDTO marca) {
        marcaService.actualizar(id, marca);
        return "redirect:/marcas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarMarca(@PathVariable Long id) {
        marcaService.eliminar(id);
        return "redirect:/marcas";
    }
}
