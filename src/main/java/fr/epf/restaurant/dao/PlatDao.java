package fr.epf.restaurant.dao;

import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.model.PlatIngredient;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PlatDao {
    private final JdbcTemplate jdbcTemplate;

    public PlatDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Plat> findAll() {
        String sql = "SELECT id, nom, description, prix FROM PLAT";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Plat.class));
    }

    public Plat findById(Long id) {
        String sqlPlat = "SELECT * FROM PLAT WHERE id = ?";
        Plat plat = jdbcTemplate.queryForObject(sqlPlat, new BeanPropertyRowMapper<>(Plat.class), id);

        if (plat != null) {
            plat.setIngredients(getIngredientsByPlatId(id));
        }
        return plat;
    }

    private List<PlatIngredient> getIngredientsByPlatId(Long platId) {
        String sql = "SELECT i.id, i.nom, i.unite, i.stock_actuel AS stockActuel, " +
                     "i.seuil_alerte AS seuilAlerte, pi.quantite_requise AS quantiteRequise " +
                     "FROM INGREDIENT i " +
                     "JOIN PLAT_INGREDIENT pi ON i.id = pi.ingredient_id " +
                     "WHERE pi.plat_id = ?";

        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Ingredient ing = new Ingredient(
                rs.getLong("id"),
                rs.getString("nom"),
                rs.getString("unite"),
                rs.getDouble("stockActuel"),
                rs.getDouble("seuilAlerte")
            );
            return new PlatIngredient(ing, rs.getDouble("quantiteRequise"));
        }, platId);
    }
}