package com.maquinaria.controller;

import com.maquinaria.model.OperadorMaquinaria;
import com.maquinaria.repository.OperadorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/operadores")
public class OperadorController {

    private final OperadorRepository repo;

    public OperadorController(OperadorRepository repo) {
        this.repo = repo;
    }

    // LISTAR (paginado básico 3)
    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page, Model model) {
        List<OperadorMaquinaria> lista = repo.findAll(page, 3);
        model.addAttribute("operadores", lista);
        model.addAttribute("currentPage", page);
        return "operador/lista";
    }

    // FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("operador", new OperadorMaquinaria());
        return "operador/form";
    }

    // GUARDAR
    @PostMapping
    public String guardar(@ModelAttribute OperadorMaquinaria op, Model model) {

        if (op.getNombreCompleto() == null || op.getNombreCompleto().isBlank()) {
            model.addAttribute("error", "El nombre es obligatorio");
            model.addAttribute("operador", op);
            return "operador/form";
        }

        if (op.getFechaIngreso() == null ||
                op.getFechaIngreso().isBefore(LocalDate.now())) {
            model.addAttribute("error", "La fecha debe ser hoy o futura");
            model.addAttribute("operador", op);
            return "operador/form";
        }

        if (op.getTipoMaquinaria() == null) {
            model.addAttribute("error", "Debe seleccionar un tipo de maquinaria");
            model.addAttribute("operador", op);
            return "operador/form";
        }

        repo.save(op);
        return "redirect:/operadores";
    }

    // FORM EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        OperadorMaquinaria op = repo.findById(id);
        if (op == null) {
            model.addAttribute("error", "Operador no encontrado");
            return "operador/lista";
        }
        model.addAttribute("operador", op);
        return "operador/form";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repo.delete(id);
        return "redirect:/operadores";
    }

    // FORM BUSQUEDA (por ID)
    @GetMapping("/busqueda")
    public String formBusqueda() {
        return "operador/busqueda";
    }

    // BUSCAR POR ID
    @GetMapping("/buscar")
    public String buscar(@RequestParam Integer id, Model model) {
        OperadorMaquinaria op = repo.findById(id);

        if (op == null) {
            model.addAttribute("error", "No existe operador con ese ID");
            return "operador/busqueda";
        }

        model.addAttribute("operador", op);
        return "operador/resultado";
    }

    // BUSCAR TODOS (sin paginar, para “buscar todos”)
    @GetMapping("/buscarTodos")
    public String buscarTodos(Model model) {
        model.addAttribute("operadores", repo.findAll(0, 100));
        return "operador/lista";
    }
}