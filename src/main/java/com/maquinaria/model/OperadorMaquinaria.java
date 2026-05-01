package com.maquinaria.model;

import com.maquinaria.model.enums.TipoMaquinaria;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class OperadorMaquinaria {

    private Integer id;

    @NotBlank
    private String nombreCompleto;

    @FutureOrPresent
    private LocalDate fechaIngreso;

    private TipoMaquinaria tipoMaquinaria;

    private Boolean activo;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public TipoMaquinaria getTipoMaquinaria() {
        return tipoMaquinaria;
    }

    public void setTipoMaquinaria(TipoMaquinaria tipoMaquinaria) {
        this.tipoMaquinaria = tipoMaquinaria;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}