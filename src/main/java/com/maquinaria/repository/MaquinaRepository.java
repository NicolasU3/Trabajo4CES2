package com.maquinaria.repository;

import com.maquinaria.model.Maquina;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MaquinaRepository implements EJEMPLO<Maquina> {

    private final JdbcTemplate jdbc;

    public MaquinaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Maquina> findAll(int page, int size) {
        int offset = page * size;

        String sql = "SELECT * FROM maquina LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{size, offset}, (rs, rowNum) -> {
            Maquina m = new Maquina();

            m.setId(rs.getInt("id"));
            m.setNombre(rs.getString("nombre"));
            m.setTipo(
                    rs.getString("tipo") != null
                            ? com.maquinaria.model.enums.TipoMaquinaria.valueOf(rs.getString("tipo"))
                            : null
            );
            m.setEstado(rs.getBoolean("estado"));
            m.setFechaRegistro(rs.getDate("fecha_registro").toLocalDate());

            return m;
        });
    }

    @Override
    public Maquina findById(Integer id) {
        String sql = "SELECT * FROM maquina WHERE id=?";

        return jdbc.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {
            Maquina m = new Maquina();

            m.setId(rs.getInt("id"));
            m.setNombre(rs.getString("nombre"));
            m.setTipo(com.maquinaria.model.enums.TipoMaquinaria.valueOf(rs.getString("tipo")));
            m.setEstado(rs.getBoolean("estado"));
            m.setFechaRegistro(rs.getDate("fecha_registro").toLocalDate());

            return m;
        });
    }

    @Override
    public void save(Maquina m) {
        String sql = "INSERT INTO maquina (nombre, tipo, estado, fecha_registro) VALUES (?, ?, ?, ?)";

        jdbc.update(sql,
                m.getNombre(),
                m.getTipo().name(),
                m.getEstado(),
                m.getFechaRegistro()
        );
    }

    @Override
    public void update(Maquina m) {
        String sql = "UPDATE maquina SET nombre=?, tipo=?, estado=?, fecha_registro=? WHERE id=?";

        jdbc.update(sql,
                m.getNombre(),
                m.getTipo().name(),
                m.getEstado(),
                m.getFechaRegistro(),
                m.getId()
        );
    }

    @Override
    public void delete(Integer id) {
        jdbc.update("DELETE FROM maquina WHERE id=?", id);
    }
}