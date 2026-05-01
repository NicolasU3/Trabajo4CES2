package com.maquinaria.model;

import com.maquinaria.model.enums.EstadoUso;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class MaquinaAsignada {

    private Integer id;

    @NotNull
    private Integer operadorId;

    @NotNull
    private Integer maquinaId;

    @FutureOrPresent
    private LocalDate fechaAsignacion;

    private EstadoUso estadoUso;

    @NotNull
    private Integer prioridadAsignacion;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOperadorId() {
        return operadorId;
    }

    public void setOperadorId(Integer operadorId) {
        this.operadorId = operadorId;
    }

    public Integer getMaquinaId() {
        return maquinaId;
    }

    public void setMaquinaId(Integer maquinaId) {
        this.maquinaId = maquinaId;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }

    public EstadoUso getEstadoUso() {
        return estadoUso;
    }

    public void setEstadoUso(EstadoUso estadoUso) {
        this.estadoUso = estadoUso;
    }

    public Integer getPrioridadAsignacion() {
        return prioridadAsignacion;
    }

    public void setPrioridadAsignacion(Integer prioridadAsignacion) {
        this.prioridadAsignacion = prioridadAsignacion;
    }
}