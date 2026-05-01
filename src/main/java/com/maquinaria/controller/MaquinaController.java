package com.maquinaria.controller;

import com.maquinaria.model.Maquina;
import com.maquinaria.repository.MaquinaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/maquinas")
public class MaquinaController {

    private final MaquinaRepository repo;

    public MaquinaController(MaquinaRepository repo) {
        this.repo = repo;
    }

    // ✅ LISTAR
    @GetMapping
    public String listar(Model model) {
        List<Maquina> lista = repo.findAll(0, 3);
        model.addAttribute("maquinas", lista);
        return "maquina/lista";
    }

    // ✅ FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("maquina", new Maquina());
        return "maquina/form";
    }

    // ✅ GUARDAR
    @PostMapping
    public String guardar(@ModelAttribute Maquina m, Model model) {

        if (m.getNombre() == null || m.getNombre().isBlank()) {
            model.addAttribute("error", "El nombre es obligatorio");
            model.addAttribute("maquina", m);
            return "maquina/form";
        }

        repo.save(m);
        return "redirect:/maquinas";
    }

    // ✅ EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Maquina m = repo.findById(id);

        if (m == null) {
            model.addAttribute("error", "Máquina no encontrada");
            return "maquina/lista";
        }

        model.addAttribute("maquina", m);
        return "maquina/form";
    }

    // ✅ ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repo.delete(id);
        return "redirect:/maquinas";
    }

    // ✅ FORM BUSQUEDA
    @GetMapping("/busqueda")
    public String formBusqueda() {
        return "maquina/busqueda";
    }

    // ✅ BUSCAR POR ID
    @GetMapping("/buscar")
    public String buscar(@RequestParam Integer id, Model model) {

        Maquina m = repo.findById(id);

        if (m == null) {
            model.addAttribute("error", "No existe la máquina");
            return "maquina/busqueda";
        }

        model.addAttribute("maquina", m);
        return "maquina/resultado";
    }
}