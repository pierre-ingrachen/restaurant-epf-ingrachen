package fr.epf.restaurant.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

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
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>( CommandeClient.class));
    }

    public CommandeClient findById(Long id) {
        String sql = "SELECT * FROM COMMANDE_CLIENT WHERE CLIENT_ID = ?";
        return jdbcTemplate.queryForObject(
            sql,
            new BeanPropertyRowMapper<>(CommandeClient.class),
            id
        );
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
}
