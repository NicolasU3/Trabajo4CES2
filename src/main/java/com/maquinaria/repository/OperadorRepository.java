package com.maquinaria.repository;

import com.maquinaria.model.OperadorMaquinaria;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OperadorRepository implements EJEMPLO<OperadorMaquinaria> {

    private final JdbcTemplate jdbc;

    public OperadorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<OperadorMaquinaria> findAll(int page, int size) {
        int offset = page * size;

        String sql = "SELECT * FROM operador_maquinaria LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{size, offset}, (rs, rowNum) -> {
            OperadorMaquinaria o = new OperadorMaquinaria();
            o.setId(rs.getInt("id"));
            o.setNombreCompleto(rs.getString("nombre_completo"));
            return o;
        });
    }

    @Override
    public OperadorMaquinaria findById(Integer id) {
        String sql = "SELECT * FROM operador_maquinaria WHERE id=?";

        return jdbc.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {
            OperadorMaquinaria o = new OperadorMaquinaria();
            o.setId(rs.getInt("id"));
            o.setNombreCompleto(rs.getString("nombre_completo"));
            return o;
        });
    }

    @Override
    public void save(OperadorMaquinaria o) {

        String sql = "INSERT INTO operador_maquinaria " +
                "(nombre_completo, fecha_ingreso, tipo_maquinaria, activo) " +
                "VALUES (?, ?, ?, ?)";

        jdbc.update(sql,
                o.getNombreCompleto(),
                o.getFechaIngreso(),
                o.getTipoMaquinaria().name(),
                o.getActivo()
        );
    }

    @Override
    public void update(OperadorMaquinaria o) {

        String sql = "UPDATE operador_maquinaria SET " +
                "nombre_completo=?, fecha_ingreso=?, tipo_maquinaria=?, activo=? " +
                "WHERE id=?";

        jdbc.update(sql,
                o.getNombreCompleto(),
                o.getFechaIngreso(),
                o.getTipoMaquinaria().name(),
                o.getActivo(),
                o.getId()
        );
    }

    @Override
    public void delete(Integer id) {
        jdbc.update("DELETE FROM operador_maquinaria WHERE id=?", id);
    }
}