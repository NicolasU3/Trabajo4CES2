package com.maquinaria.model;

import com.maquinaria.model.enums.EstadoLicencia;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class LicenciaOperador {

    private Integer id;

    @NotNull
    private Integer operadorId;

    @NotBlank
    private String numeroLicencia;

    @FutureOrPresent
    private LocalDate fechaExpedicion;

    private EstadoLicencia estadoLicencia;

    @NotBlank
    private String tipoMaquinariaPermitida;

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

    public String getNumeroLicencia() {
        return numeroLicencia;
    }

    public void setNumeroLicencia(String numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    public LocalDate getFechaExpedicion() {
        return fechaExpedicion;
    }

    public void setFechaExpedicion(LocalDate fechaExpedicion) {
        this.fechaExpedicion = fechaExpedicion;
    }

    public EstadoLicencia getEstadoLicencia() {
        return estadoLicencia;
    }

    public void setEstadoLicencia(EstadoLicencia estadoLicencia) {
        this.estadoLicencia = estadoLicencia;
    }

    public String getTipoMaquinariaPermitida() {
        return tipoMaquinariaPermitida;
    }

    public void setTipoMaquinariaPermitida(String tipoMaquinariaPermitida) {
        this.tipoMaquinariaPermitida = tipoMaquinariaPermitida;
    }
}