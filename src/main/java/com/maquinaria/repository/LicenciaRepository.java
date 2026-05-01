package com.maquinaria.repository;

import com.maquinaria.model.LicenciaOperador;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LicenciaRepository implements EJEMPLO<LicenciaOperador> {

    private final JdbcTemplate jdbc;

    public LicenciaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<LicenciaOperador> findAll(int page, int size) {

        int offset = page * size;

        String sql = "SELECT * FROM licencia_operador LIMIT ? OFFSET ?";

        return jdbc.query(sql, new Object[]{size, offset}, (rs, rowNum) -> {

            LicenciaOperador l = new LicenciaOperador();

            l.setId(rs.getInt("id"));
            l.setOperadorId(rs.getInt("operador_id"));
            l.setNumeroLicencia(rs.getString("numero_licencia"));
            l.setFechaExpedicion(rs.getDate("fecha_expedicion").toLocalDate());

            // 🔥 IMPORTANTE: ENUM
            l.setEstadoLicencia(
                    rs.getString("estado_licencia") != null
                            ? Enum.valueOf(
                            com.maquinaria.model.enums.EstadoLicencia.class,
                            rs.getString("estado_licencia")
                    )
                            : null
            );

            l.setTipoMaquinariaPermitida(rs.getString("tipo_maquinaria_permitida"));

            return l;
        });
    }

    @Override
    public LicenciaOperador findById(Integer id) {

        String sql = "SELECT * FROM licencia_operador WHERE id=?";

        return jdbc.queryForObject(sql, new Object[]{id}, (rs, rowNum) -> {

            LicenciaOperador l = new LicenciaOperador();

            l.setId(rs.getInt("id"));
            l.setOperadorId(rs.getInt("operador_id"));
            l.setNumeroLicencia(rs.getString("numero_licencia"));
            l.setFechaExpedicion(rs.getDate("fecha_expedicion").toLocalDate());

            l.setEstadoLicencia(
                    Enum.valueOf(
                            com.maquinaria.model.enums.EstadoLicencia.class,
                            rs.getString("estado_licencia")
                    )
            );

            l.setTipoMaquinariaPermitida(rs.getString("tipo_maquinaria_permitida"));

            return l;
        });
    }

    @Override
    public void save(LicenciaOperador l) {

        String sql = "INSERT INTO licencia_operador " +
                "(operador_id, numero_licencia, fecha_expedicion, estado_licencia, tipo_maquinaria_permitida) " +
                "VALUES (?, ?, ?, ?, ?)";

        jdbc.update(sql,
                l.getOperadorId(),
                l.getNumeroLicencia(),
                l.getFechaExpedicion(),
                l.getEstadoLicencia().name(),
                l.getTipoMaquinariaPermitida()
        );
    }

    @Override
    public void update(LicenciaOperador l) {

        String sql = "UPDATE licencia_operador SET " +
                "operador_id=?, numero_licencia=?, fecha_expedicion=?, estado_licencia=?, tipo_maquinaria_permitida=? " +
                "WHERE id=?";

        jdbc.update(sql,
                l.getOperadorId(),
                l.getNumeroLicencia(),
                l.getFechaExpedicion(),
                l.getEstadoLicencia().name(),
                l.getTipoMaquinariaPermitida(),
                l.getId()
        );
    }

    @Override
    public void delete(Integer id) {
        jdbc.update("DELETE FROM licencia_operador WHERE id=?", id);
    }
}