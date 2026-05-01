package com.maquinaria.repository;

import com.maquinaria.model.TareaAsignada;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TareaRepository implements EJEMPLO<TareaAsignada> {

    private final JdbcTemplate jdbc;

    public TareaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<TareaAsignada> findAll(int page, int size) {

        int offset = page * size;

        String sql = "SELECT * FROM tarea_asignada LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{size, offset}, (rs, rowNum) -> {

            TareaAsignada t = new TareaAsignada();

            t.setId(rs.getInt("id"));
            t.setOperadorId(rs.getInt("operador_id"));
            t.setCodigoTarea(rs.getString("codigo_tarea"));
            t.setDescripcion(rs.getString("descripcion"));

            // ENUM
            t.setEstadoTarea(
                    rs.getString("estado_tarea") != null
                            ? com.maquinaria.model.enums.EstadoTarea.valueOf(rs.getString("estado_tarea"))
                            : null
            );

            t.setFechaAsignacion(rs.getDate("fecha_asignacion").toLocalDate());

            return t;
        });
    }

    public List<TareaAsignada> findByOperadorId(int operadorId, int page, int size) {

        int offset = page * size;

        String sql = "SELECT * FROM tarea_asignada WHERE operador_id=? LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{operadorId, size, offset}, (rs, rowNum) -> {

            TareaAsignada t = new TareaAsignada();

            t.setId(rs.getInt("id"));
            t.setOperadorId(rs.getInt("operador_id"));
            t.setCodigoTarea(rs.getString("codigo_tarea"));
            t.setDescripcion(rs.getString("descripcion"));

            t.setEstadoTarea(
                    rs.getString("estado_tarea") != null
                            ? com.maquinaria.model.enums.EstadoTarea.valueOf(rs.getString("estado_tarea"))
                            : null
            );

            t.setFechaAsignacion(rs.getDate("fecha_asignacion").toLocalDate());

            return t;
        });
    }




    @Override
    public TareaAsignada findById(Integer id) {

        String sql = "SELECT * FROM tarea_asignada WHERE id = ?";

        return jdbc.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {

            TareaAsignada t = new TareaAsignada();

            t.setId(rs.getInt("id"));
            t.setOperadorId(rs.getInt("operador_id"));
            t.setCodigoTarea(rs.getString("codigo_tarea"));
            t.setDescripcion(rs.getString("descripcion"));

            // ENUM
            String estado = rs.getString("estado_tarea");
            if (estado != null) {
                t.setEstadoTarea(
                        com.maquinaria.model.enums.EstadoTarea.valueOf(estado)
                );
            }

            // FECHA
            if (rs.getDate("fecha_asignacion") != null) {
                t.setFechaAsignacion(
                        rs.getDate("fecha_asignacion").toLocalDate()
                );
            }

            return t;
        });
    }

    @Override
    public void save(TareaAsignada t) {

        String sql = "INSERT INTO tarea_asignada " +
                "(operador_id, codigo_tarea, descripcion, estado_tarea, fecha_asignacion) " +
                "VALUES (?, ?, ?, ?, ?)";

        jdbc.update(sql,
                t.getOperadorId(),
                t.getCodigoTarea(),
                t.getDescripcion(),
                t.getEstadoTarea().name(),
                t.getFechaAsignacion()
        );
    }

    @Override
    public void update(TareaAsignada t) {

        String sql = "UPDATE tarea_asignada SET " +
                "operador_id=?, codigo_tarea=?, descripcion=?, estado_tarea=?, fecha_asignacion=? " +
                "WHERE id=?";

        jdbc.update(sql,
                t.getOperadorId(),
                t.getCodigoTarea(),
                t.getDescripcion(),
                t.getEstadoTarea().name(),
                t.getFechaAsignacion(),
                t.getId()
        );
    }

    @Override
    public void delete(Integer id) {
        jdbc.update("DELETE FROM tarea_asignada WHERE id=?", id);
    }
}