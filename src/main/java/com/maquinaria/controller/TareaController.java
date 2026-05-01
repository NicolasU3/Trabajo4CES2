package com.maquinaria.controller;

import com.maquinaria.model.TareaAsignada;
import com.maquinaria.repository.TareaRepository;
import com.maquinaria.repository.OperadorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

        import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/tareas")
public class TareaController {

    private final TareaRepository repo;
    private final OperadorRepository operadorRepo;

    public TareaController(TareaRepository repo, OperadorRepository operadorRepo) {
        this.repo = repo;
        this.operadorRepo = operadorRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tareas", repo.findAll(0, 3));
        return "tarea/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("tarea", new TareaAsignada());
        return "tarea/form";
    }

    @PostMapping
    public String guardar(@ModelAttribute TareaAsignada t, Model model) {

        if (operadorRepo.findById(t.getOperadorId()) == null) {
            model.addAttribute("error", "El operador no existe");
            model.addAttribute("tarea", t);
            return "tarea/form";
        }

        if (t.getDescripcion() == null || t.getDescripcion().isEmpty()) {
            model.addAttribute("error", "La descripción es obligatoria");
            model.addAttribute("tarea", t);
            return "tarea/form";
        }

        if (t.getFechaAsignacion() == null ||
                t.getFechaAsignacion().isBefore(java.time.LocalDate.now())) {
            model.addAttribute("error", "La fecha debe ser hoy o futura");
            model.addAttribute("tarea", t);
            return "tarea/form";
        }

        if (t.getEstadoTarea() == null) {
            model.addAttribute("error", "Debe seleccionar un estado");
            model.addAttribute("tarea", t);
            return "tarea/form";
        }

        repo.save(t);
        return "redirect:/tareas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("tarea", repo.findById(id));
        return "tarea/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repo.delete(id);
        return "redirect:/tareas";
    }

    // FORM BUSQUEDA
    @GetMapping("/busqueda")
    public String formBusqueda() {
        return "tarea/busqueda";
    }

    // BUSCAR POR OPERADOR
    @GetMapping("/buscar")
    public String buscar(@RequestParam Integer operadorId, Model model) {
        List<TareaAsignada> lista = repo.findByOperadorId(operadorId, 0, 100);

        if (lista.isEmpty()) {
            model.addAttribute("error", "No hay tareas para ese operador");
        }

        model.addAttribute("tareas", lista);
        return "tarea/lista";
    }
}