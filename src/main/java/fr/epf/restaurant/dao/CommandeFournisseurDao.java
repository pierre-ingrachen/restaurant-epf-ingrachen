package fr.epf.restaurant.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import fr.epf.restaurant.model.CommandeFournisseur;
import fr.epf.restaurant.model.LigneCommandeFournisseur;

import java.sql.PreparedStatement;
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

    @Transactional
    public CommandeFournisseur create(CommandeFournisseur commandeFournisseur) {
        String sql = "INSERT INTO COMMANDE_FOURNISSEUR (fournisseur_id, date_commande, statut) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] { "id" });
            ps.setLong(1, commandeFournisseur.getFournisseurId());
            ps.setDate(2, java.sql.Date.valueOf(commandeFournisseur.getDateCommande()));
            ps.setString(3, commandeFournisseur.getStatut());
            return ps;
        }, keyHolder);
        Long commandeId = keyHolder.getKey().longValue();
        commandeFournisseur.setId(commandeId);
        String sqlLigne = "INSERT INTO LIGNE_COMMANDE_FOURNISSEUR " +
         "(commande_fournisseur_id, ingredient_id, quantite_commandee, prix_unitaire) VALUES (?, ?, ?, ?)";
        for (LigneCommandeFournisseur ligne : commandeFournisseur.getLigneCommandeFournisseurs()) {
            jdbcTemplate.update(sqlLigne, commandeId, ligne.getIngredientId(),
             ligne.getQuantiteCommandee(), ligne.getPrixUnitaire());
        }
        return commandeFournisseur;
    }
}
