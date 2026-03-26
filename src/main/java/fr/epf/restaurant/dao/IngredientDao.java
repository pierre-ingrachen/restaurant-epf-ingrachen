package fr.epf.restaurant.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.model.RecommandationCommande;

import java.util.List;

@Repository

public class IngredientDao {
    private final JdbcTemplate jdbcTemplate;

    public IngredientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Ingredient> findAll() {
        String sql = "SELECT * FROM INGREDIENT";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>( Ingredient.class));
    }

    public Ingredient findById(Long id) {
        String sql = "SELECT * FROM INGREDIENT WHERE ID = ?";
        Ingredient ingredient = jdbcTemplate.queryForObject(
            sql, new BeanPropertyRowMapper<>(Ingredient.class), id);
        return ingredient;
    }

    public List<RecommandationCommande> findPrixByIngredientId(Long ingredientId) {
        String sql = "SELECT f.id as fournisseurId, f.nom as fournisseurNom," +
                     "fi.prix_unitaire AS prixUnitaire " +
                     "FROM FOURNISSEUR f " +
                     "JOIN FOURNISSEUR_INGREDIENT fi ON f.id = fi.fournisseur_id " +
                     "WHERE fi.ingredient_id = ?";
        Double quantite = 1.0;
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            return new RecommandationCommande(
                rs.getLong("fournisseurId"),
                rs.getString("fournisseurNom"),
                rs.getBigDecimal("prixUnitaire"),
                quantite
            );
        }, ingredientId);
    }
}
