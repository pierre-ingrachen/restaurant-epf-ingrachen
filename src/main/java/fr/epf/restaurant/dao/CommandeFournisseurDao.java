package fr.epf.restaurant.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import fr.epf.restaurant.model.CommandeFournisseur;

import java.util.List;

@Repository
public class CommandeFournisseurDao {
    private final JdbcTemplate jdbcTemplate;

    public CommandeFournisseurDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CommandeFournisseur> findAll() {
        String sql = "SELECT * FROM COMMANDE_FOURNISSEUR";
        return jdbcTemplate.query((sql), new BeanPropertyRowMapper<>(CommandeFournisseur.class));
    }
}
