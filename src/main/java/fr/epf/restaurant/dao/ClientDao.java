package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Client;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClientDao {
    private final JdbcTemplate jdbcTemplate;

    public ClientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Client> findAll() {
        String sql = "SELECT * FROM CLIENT";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Client.class));
    }

    public Client findById(Long id) {
        String sql = "SELECT * FROM CLIENT WHERE id = ?";
        Client client = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Client.class), id);
        return client;
    }
}