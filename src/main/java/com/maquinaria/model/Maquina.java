package com.maquinaria.model;

import com.maquinaria.model.enums.TipoMaquinaria;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class Maquina {

    private Integer id;

    @NotBlank
    private String nombre;

    private TipoMaquinaria tipo;


    private Boolean estado;

    @FutureOrPresent
    private LocalDate fechaRegistro;

    // GETTERS Y SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoMaquinaria getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaquinaria tipo) {
        this.tipo = tipo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}