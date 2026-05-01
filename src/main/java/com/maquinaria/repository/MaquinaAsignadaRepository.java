package com.maquinaria.repository;

import com.maquinaria.model.MaquinaAsignada;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MaquinaAsignadaRepository implements EJEMPLO<MaquinaAsignada> {

    private final JdbcTemplate jdbc;

    public MaquinaAsignadaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<MaquinaAsignada> findAll(int page, int size) {

        int offset = page * size;

        String sql = "SELECT * FROM maquina_asignada LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{size, offset}, (rs, rowNum) -> {

            MaquinaAsignada m = new MaquinaAsignada();

            m.setId(rs.getInt("id"));
            m.setOperadorId(rs.getInt("operador_id"));
            m.setMaquinaId(rs.getInt("maquina_id"));

            // Fecha
            m.setFechaAsignacion(
                    rs.getDate("fecha_asignacion") != null
                            ? rs.getDate("fecha_asignacion").toLocalDate()
                            : null
            );

            // ENUM
            m.setEstadoUso(
                    rs.getString("estado_uso") != null
                            ? com.maquinaria.model.enums.EstadoUso.valueOf(rs.getString("estado_uso"))
                            : null
            );

            m.setPrioridadAsignacion(rs.getInt("prioridad_asignacion"));

            return m;
        });
    }


    public List<MaquinaAsignada> findByOperadorId(int operadorId, int page, int size) {

        int offset = page * size;

        String sql = "SELECT * FROM maquina_asignada WHERE operador_id=? LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{operadorId, size, offset}, (rs, rowNum) -> {

            MaquinaAsignada m = new MaquinaAsignada();

            m.setId(rs.getInt("id"));
            m.setOperadorId(rs.getInt("operador_id"));
            m.setMaquinaId(rs.getInt("maquina_id"));

            m.setFechaAsignacion(rs.getDate("fecha_asignacion").toLocalDate());

            m.setEstadoUso(
                    rs.getString("estado_uso") != null
                            ? com.maquinaria.model.enums.EstadoUso.valueOf(rs.getString("estado_uso"))
                            : null
            );

            m.setPrioridadAsignacion(rs.getInt("prioridad_asignacion"));

            return m;
        });
    }



    @Override
    public MaquinaAsignada findById(Integer id) {

        String sql = "SELECT * FROM maquina_asignada WHERE id = ?";

        return jdbc.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {

            MaquinaAsignada m = new MaquinaAsignada();

            m.setId(rs.getInt("id"));
            m.setOperadorId(rs.getInt("operador_id"));
            m.setMaquinaId(rs.getInt("maquina_id"));

            // Fecha
            m.setFechaAsignacion(
                    rs.getDate("fecha_asignacion") != null
                            ? rs.getDate("fecha_asignacion").toLocalDate()
                            : null
            );

            // ENUM
            m.setEstadoUso(
                    rs.getString("estado_uso") != null
                            ? com.maquinaria.model.enums.EstadoUso.valueOf(rs.getString("estado_uso"))
                            : null
            );

            m.setPrioridadAsignacion(rs.getInt("prioridad_asignacion"));

            return m;
        });
    }

    @Override
    public void save(MaquinaAsignada m) {

        String sql = "INSERT INTO maquina_asignada " +
                "(operador_id, maquina_id, fecha_asignacion, estado_uso, prioridad_asignacion) " +
                "VALUES (?, ?, ?, ?, ?)";

        jdbc.update(sql,
                m.getOperadorId(),
                m.getMaquinaId(),
                m.getFechaAsignacion(),
                m.getEstadoUso().name(),
                m.getPrioridadAsignacion()
        );
    }

    @Override
    public void update(MaquinaAsignada m) {

        String sql = "UPDATE maquina_asignada SET " +
                "operador_id=?, maquina_id=?, fecha_asignacion=?, estado_uso=?, prioridad_asignacion=? " +
                "WHERE id=?";

        jdbc.update(sql,
                m.getOperadorId(),
                m.getMaquinaId(),
                m.getFechaAsignacion(),
                m.getEstadoUso().name(),
                m.getPrioridadAsignacion(),
                m.getId()
        );
    }

    @Override
    public void delete(Integer id) {
        jdbc.update("DELETE FROM maquina_asignada WHERE id=?", id);
    }
}