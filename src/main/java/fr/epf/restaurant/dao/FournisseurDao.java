package fr.epf.restaurant.dao;


import fr.epf.restaurant.model.Fournisseur;
import fr.epf.restaurant.model.PrixIngredient;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FournisseurDao {
    private final JdbcTemplate jdbcTemplate;

    public FournisseurDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Fournisseur> findAll() {
        String sql = "SELECT id,nom,contact,email FROM FOURNISSEUR";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Fournisseur.class));
    }

    public Fournisseur findById(Long id) {
        String sql = "SELECT id,nom,contact,email FROM FOURNISSEUR WHERE ID = ?";
        Fournisseur fournisseur = jdbcTemplate.queryForObject(
            sql, new BeanPropertyRowMapper<>(Fournisseur.class), id);
        return fournisseur;
    }

    public List<PrixIngredient> findCatalogueById(Long fournisseurId) {
        String sql = "SELECT i.id as ingredientId, i.nom as ingredientNom, i.unite as ingredientUnite" +
                     ", fi.prix_unitaire AS prixUnitaire " +
                     "FROM INGREDIENT i " +
                     "JOIN FOURNISSEUR_INGREDIENT fi ON i.id = fi.ingredient_id " +
                     "WHERE fi.fournisseur_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            return new PrixIngredient(
                rs.getLong("ingredientId"),
                rs.getString("ingredientNom"),
                rs.getString("ingredientUnite"),
                rs.getBigDecimal("prixUnitaire")
            );
        }, fournisseurId);
    }
}