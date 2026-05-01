package com.maquinaria.repository;

import java.util.List;

public interface EJEMPLO<T> {

    // Listar con paginación
    List<T> findAll(int page, int size);

    // Buscar por ID
    T findById(Integer id);

    // Guardar nuevo registro
    void save(T entity);

    // Actualizar registro existente
    void update(T entity);

    // Eliminar por ID
    void delete(Integer id);
}