package com.maquinaria.controller;

import com.maquinaria.model.MaquinaAsignada;
import com.maquinaria.repository.MaquinaAsignadaRepository;
import com.maquinaria.repository.OperadorRepository;
import com.maquinaria.repository.MaquinaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/maquinas-asignadas")
public class MaquinaAsignadaController {

    private final MaquinaAsignadaRepository repo;
    private final OperadorRepository operadorRepo;
    private final MaquinaRepository maquinaRepo;

    public MaquinaAsignadaController(MaquinaAsignadaRepository repo,
                                     OperadorRepository operadorRepo,
                                     MaquinaRepository maquinaRepo) {
        this.repo = repo;
        this.operadorRepo = operadorRepo;
        this.maquinaRepo = maquinaRepo;
    }

    // ✅ LISTAR
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("maquinas", repo.findAll(0, 3));
        return "makina/lista";
    }

    // ✅ FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("maquina", new MaquinaAsignada());
        return "makina/form-maquina";
    }

    // ✅ GUARDAR
    @PostMapping
    public String guardar(@ModelAttribute MaquinaAsignada m, Model model) {

        if (operadorRepo.findById(m.getOperadorId()) == null) {
            model.addAttribute("error", "El operador no existe");
            return "makina/form-maquina";
        }

        if (maquinaRepo.findById(m.getMaquinaId()) == null) {
            model.addAttribute("error", "La máquina no existe");
            return "makina/form-maquina";
        }

        if (m.getFechaAsignacion() == null ||
                m.getFechaAsignacion().isBefore(LocalDate.now())) {
            model.addAttribute("error", "La fecha debe ser hoy o futura");
            return "makina/form-maquina";
        }

        if (m.getPrioridadAsignacion() <= 0) {
            model.addAttribute("error", "La prioridad debe ser mayor a 0");
            return "makina/form-maquina";
        }

        repo.save(m);
        return "redirect:/maquinas-asignadas";
    }

    // ✅ EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {

        MaquinaAsignada m = repo.findById(id);

        if (m == null) {
            model.addAttribute("error", "Registro no encontrado");
            return "makina/lista";
        }

        model.addAttribute("maquina", m);
        return "makina/form-maquina";
    }

    // ✅ ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repo.delete(id);
        return "redirect:/maquinas-asignadas";
    }

    // ✅ FORM BUSQUEDA
    @GetMapping("/busqueda")
    public String formBusqueda() {
        return "makina/busqueda";
    }

    // ✅ BUSCAR POR OPERADOR
    @GetMapping("/buscar")
    public String buscar(@RequestParam Integer operadorId, Model model) {

        List<MaquinaAsignada> lista = repo.findByOperadorId(operadorId, 0, 100);

        if (lista.isEmpty()) {
            model.addAttribute("error", "No hay máquinas asignadas para este operador");
        }

        model.addAttribute("maquinas", lista);
        return "makina/lista";
    }
}