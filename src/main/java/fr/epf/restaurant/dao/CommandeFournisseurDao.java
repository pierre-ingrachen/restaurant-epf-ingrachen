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
            List<CommandeFournisseur> commandes = jdbcTemplate.query(sql, (rs, rowNum) -> {
            CommandeFournisseur c = new CommandeFournisseur();
            c.setId(rs.getLong("id"));
            c.setFournisseurId(rs.getLong("fournisseur_id"));
            c.setDateCommande(rs.getDate("date_commande").toLocalDate());
            c.setStatut(rs.getString("statut"));
            return c;
        });

        String sqlLignes = "SELECT * FROM LIGNE_COMMANDE_FOURNISSEUR WHERE commande_fournisseur_id = ?";
        for (CommandeFournisseur commande : commandes) {
            List<LigneCommandeFournisseur> lignes = jdbcTemplate.query(sqlLignes, (rs, rowNum) -> {
                LigneCommandeFournisseur ligne = new LigneCommandeFournisseur();
                ligne.setIngredientId(rs.getLong("ingredient_id"));
                ligne.setQuantiteCommandee(rs.getDouble("quantite_commandee"));
                ligne.setPrixUnitaire(rs.getBigDecimal("prix_unitaire"));
                return ligne;
            }, commande.getId());
            commande.setLigneCommandeFournisseurs(lignes);
        }
        return commandes;
    }

    public CommandeFournisseur findById(Long id) {
        String sql = "SELECT * FROM COMMANDE_FOURNISSEUR WHERE ID = ?";
        CommandeFournisseur commandeFournisseur = jdbcTemplate.queryForObject(
            sql,new BeanPropertyRowMapper<>(CommandeFournisseur.class),id);
        String sqlLignes = "SELECT * FROM LIGNE_COMMANDE_FOURNISSEUR WHERE commande_fournisseur_id = ?";
        List<LigneCommandeFournisseur> lignes = jdbcTemplate.query(sqlLignes, (rs, rowNum) -> {
            LigneCommandeFournisseur ligne = new LigneCommandeFournisseur();
            ligne.setIngredientId(rs.getLong("ingredient_id"));
            ligne.setQuantiteCommandee(rs.getDouble("quantite_commandee"));
            ligne.setPrixUnitaire(rs.getBigDecimal("prix_unitaire"));
            return ligne;
        }, commandeFournisseur.getId());
        commandeFournisseur.setLigneCommandeFournisseurs(lignes);
        return commandeFournisseur;
    }

    public void envoyerCommande(Long id) {
        String sql = "UPDATE COMMANDE_FOURNISSEUR SET STATUT = 'ENVOYEE' WHERE ID = ?";
        jdbcTemplate.update(sql, id);
    }

    public void recevoirCommande(Long id) {
        String sql = "UPDATE COMMANDE_FOURNISSEUR SET STATUT = 'RECUE' WHERE ID = ?";
        jdbcTemplate.update(sql,id);
        CommandeFournisseur commande = findById(id);
        for (LigneCommandeFournisseur ligne : commande.getLigneCommandeFournisseurs()) {
            String sqlLignes = "UPDATE INGREDIENT SET STOCK_ACTUEL = STOCK_ACTUEL + ? WHERE ID = ?";
            jdbcTemplate.update(sqlLignes, ligne.getQuantiteCommandee(), ligne.getIngredientId());
        }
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

    public void delete(Long id) {
        String sqlLignes = "DELETE FROM LIGNE_COMMANDE_FOURNISSEUR WHERE COMMANDE_FOURNISSEUR_ID = ?";
        jdbcTemplate.update(sqlLignes, id);
        String sql = "DELETE FROM COMMANDE_FOURNISSEUR WHERE ID = ?";
        jdbcTemplate.update(sql, id);
    }
}
