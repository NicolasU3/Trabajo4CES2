package com.maquinaria.controller;

import com.maquinaria.model.LicenciaOperador;
import com.maquinaria.repository.LicenciaRepository;
import com.maquinaria.repository.OperadorRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/licencias")
public class LicenciaController {

    private final LicenciaRepository repo;
    private final OperadorRepository operadorRepo;

    public LicenciaController(LicenciaRepository repo,
                              OperadorRepository operadorRepo) {
        this.repo = repo;
        this.operadorRepo = operadorRepo;
    }

    // 🔍 LISTAR
    @GetMapping
    public String listar(Model model) {
        List<LicenciaOperador> lista = repo.findAll(0, 10);
        model.addAttribute("licencias", lista);
        return "licencia/lista";
    }

    // ➕ FORM NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("licencia", new LicenciaOperador());
        return "licencia/form";
    }

    // 💾 GUARDAR (CON VALIDACIONES)
    @PostMapping
    public String guardar(@ModelAttribute LicenciaOperador l, Model model) {

        // ✔ VALIDACIÓN: operador existe
        if (l.getOperadorId() == null || operadorRepo.findById(l.getOperadorId()) == null) {
            model.addAttribute("error", "El operador no existe");
            return "licencia/form";
        }

        // ✔ VALIDACIÓN: número obligatorio
        if (l.getNumeroLicencia() == null || l.getNumeroLicencia().isEmpty()) {
            model.addAttribute("error", "El número de licencia es obligatorio");
            return "licencia/form";
        }

        // ✔ VALIDACIÓN: fecha válida
        if (l.getFechaExpedicion() == null ||
                l.getFechaExpedicion().isBefore(LocalDate.now())) {
            model.addAttribute("error", "La fecha debe ser hoy o futura");
            return "licencia/form";
        }

        // ✔ VALIDACIÓN: tipo maquinaria
        if (l.getTipoMaquinariaPermitida() == null) {
            model.addAttribute("error", "Debe seleccionar tipo de maquinaria");
            return "licencia/form";
        }

        // ✔ VALIDACIÓN: estado licencia
        if (l.getEstadoLicencia() == null) {
            model.addAttribute("error", "Debe seleccionar estado de la licencia");
            return "licencia/form";
        }

        // ✔ GUARDAR o ACTUALIZAR
        if (l.getId() == null) {
            repo.save(l);
        } else {
            repo.update(l);
        }

        return "redirect:/licencias";
    }

    // ✏️ EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {

        LicenciaOperador licencia = repo.findById(id);

        if (licencia == null) {
            return "redirect:/licencias";
        }

        model.addAttribute("licencia", licencia);
        return "licencia/form";
    }

    // 🗑️ ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        repo.delete(id);
        return "redirect:/licencias";
    }
}