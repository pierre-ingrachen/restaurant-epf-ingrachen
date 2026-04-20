package fr.epf.restaurant.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import fr.epf.restaurant.dto.PreparationResultDto;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.LigneCommandeClient;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class CommandeClientDao {
    private final JdbcTemplate jdbcTemplate;

    public CommandeClientDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<CommandeClient> findAll() {
        String sql = "SELECT * FROM COMMANDE_CLIENT";
        List<CommandeClient> commandes = jdbcTemplate.query(sql, (rs, rowNum) -> {
            CommandeClient c = new CommandeClient();
            c.setId(rs.getLong("id"));
            c.setClientId(rs.getLong("client_id"));
            c.setDateCommande(rs.getDate("date_commande").toLocalDate());
            c.setStatut(rs.getString("statut"));
            return c;
        });

        String sqlLignes = "SELECT * FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?";
        for (CommandeClient commande : commandes) {
            List<LigneCommandeClient> lignes = jdbcTemplate.query(sqlLignes, (rs, rowNum) -> {
                LigneCommandeClient ligne = new LigneCommandeClient();
                ligne.setPlatId(rs.getLong("plat_id"));
                ligne.setQuantite(rs.getInt("quantite"));
                return ligne;
            }, commande.getId());
            commande.setLignesCommandeClient(lignes);
        }
        return commandes;
    }

    public CommandeClient findById(Long id) {
        String sql = "SELECT * FROM COMMANDE_CLIENT WHERE ID = ?";
        CommandeClient commandeClient = jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(CommandeClient.class),
                id);
        String sqlLignes = "SELECT * FROM LIGNE_COMMANDE_CLIENT WHERE commande_client_id = ?";
        List<LigneCommandeClient> lignes = jdbcTemplate.query(sqlLignes, (rs, rowNum) -> {
            LigneCommandeClient ligne = new LigneCommandeClient();
            ligne.setPlatId(rs.getLong("plat_id"));
            ligne.setQuantite(rs.getInt("quantite"));
            return ligne;
        }, commandeClient.getId());
        commandeClient.setLignesCommandeClient(lignes);
        return commandeClient;
    }

    public PreparationResultDto preparerCommande(Long id) {
        CommandeClient commande = findById(id);
        String sql = "UPDATE COMMANDE_CLIENT SET STATUT = 'EN_PREPARATION' WHERE ID = ?";
        jdbcTemplate.update(sql,id);
        PreparationResultDto preparation = new PreparationResultDto();
        preparation.setCommande(commande);
        return preparation;
    }

    public CommandeClient servirCommande(Long id) {
        CommandeClient commande = findById(id);
        if (commande.getStatut().equals("EN_PREPARATION")) {
            String sql = "UPDATE COMMANDE_CLIENT SET STATUT = 'SERVIE' WHERE ID = ?";
            jdbcTemplate.update(sql,id);
            commande.setStatut("SERVIE");
        }
        return commande;
    }

    @Transactional
    public CommandeClient create(CommandeClient commandeClient) {
        String sql = "INSERT INTO COMMANDE_CLIENT (client_id, date_commande, statut) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[] { "id" });
            ps.setLong(1, commandeClient.getClientId());
            ps.setDate(2, java.sql.Date.valueOf(commandeClient.getDateCommande()));
            ps.setString(3, commandeClient.getStatut());
            return ps;
        }, keyHolder);
        Long commandeId = keyHolder.getKey().longValue();
        commandeClient.setId(commandeId);
        String sqlLigne = "INSERT INTO LIGNE_COMMANDE_CLIENT (commande_client_id, plat_id, quantite) VALUES (?, ?, ?)";
        for (LigneCommandeClient ligne : commandeClient.getLignesCommandeClient()) {
            jdbcTemplate.update(sqlLigne, commandeId, ligne.getPlatId(), ligne.getQuantite());
        }
        return commandeClient;
    }

    public void delete(Long id) {
        String sqlLignes = "DELETE FROM LIGNE_COMMANDE_CLIENT WHERE COMMANDE_CLIENT_ID = ?";
        jdbcTemplate.update(sqlLignes, id);
        String sql = "DELETE FROM COMMANDE_CLIENT WHERE ID = ?";
        jdbcTemplate.update(sql, id);
    }
}
