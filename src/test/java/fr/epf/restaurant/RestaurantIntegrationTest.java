package fr.epf.restaurant;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.CommandeClientRequest;
import fr.epf.restaurant.dto.CommandeFournisseurRequest;
import fr.epf.restaurant.exception.StockInsuffisantException;
import fr.epf.restaurant.model.*;
import fr.epf.restaurant.service.CommandeClientService;
import fr.epf.restaurant.service.CommandeFournisseurService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestConfig.class)
@Transactional // Annule les modifications en BDD à la fin de chaque test pour garantir l'isolation
public class RestaurantIntegrationTest {

    @Autowired
    private CommandeClientService commandeClientService;

    @Autowired
    private CommandeClientDao commandeClientDao;

    @Autowired
    private CommandeFournisseurService commandeFournisseurService;

    @Autowired
    private CommandeFournisseurDao commandeFournisseurDao;

    @Autowired
    private IngredientDao ingredientDao;

    @Test
    public void testCreerCommandeClient_Success() {
        CommandeClient commande = new CommandeClient();
        commande.setClientId(1L);
        commande.setLignesCommandeClient(List.of(
                new LigneCommandeClient(null, null, 1L, 2) // 2 Quiches Lorraine
        ));

        CommandeClientRequest response = commandeClientService.creerCommandeComplete(commande);

        assertNotNull(response.getId(), "L'ID de la commande ne doit pas être null");
        assertEquals("EN_ATTENTE", response.getStatut());
        assertEquals(1L, response.getClient().getId());
        assertEquals(1, response.getLignes().size());
        assertEquals(2, response.getLignes().get(0).getQuantite());
    }

    @Test
    public void testCreerCommandeClient_ClientInexistant_ThrowsException() {
        CommandeClient commande = new CommandeClient();
        commande.setClientId(999L);
        commande.setLignesCommandeClient(List.of(
                new LigneCommandeClient(null, null, 1L, 1)
        ));

        assertThrows(DataIntegrityViolationException.class, () -> {
            commandeClientService.creerCommandeComplete(commande);
        }, "Créer une commande pour un client inexistant doit lever une DataIntegrityViolationException");
    }

    @Test
    public void testPreparerCommande_StockSuffisant_Success() {
        CommandeClient commande = new CommandeClient();
        commande.setClientId(1L);
        commande.setLignesCommandeClient(List.of(
                new LigneCommandeClient(null, null, 1L, 1) // 1 Quiche (nécessite 200g de pâte)
        ));
        CommandeClientRequest response = commandeClientService.creerCommandeComplete(commande);

        double stockPateInitial = ingredientDao.findById(1L).getStockActuel(); // Devrait être 500.0

        // Etape 2 : Préparer la commande
        commandeClientService.preparerCommande(response.getId());

        // Etape 3 : Vérifications
        CommandeClient commandeEnBase = commandeClientDao.findById(response.getId());
        assertEquals("EN_PREPARATION", commandeEnBase.getStatut(), "Le statut doit passer à EN_PREPARATION");

        double stockPateFinal = ingredientDao.findById(1L).getStockActuel();
        assertEquals(stockPateInitial - 200.0, stockPateFinal, "Le stock de pâte doit avoir été décrémenté de 200g");
    }

    @Test
    public void testPreparerCommande_StockInsuffisant_ThrowsException() {

        CommandeClient commande = new CommandeClient();
        commande.setClientId(1L);
        commande.setLignesCommandeClient(List.of(
                new LigneCommandeClient(null, null, 1L, 100) 
        ));
        CommandeClientRequest response = commandeClientService.creerCommandeComplete(commande);

        StockInsuffisantException exception = assertThrows(StockInsuffisantException.class, () -> {
            commandeClientService.preparerCommande(response.getId());
        });

        assertTrue(exception.getMessage().contains("Quantité insuffisante de Pate brisee"));
    }

    @Test
    public void testServirCommande_Success() {
        CommandeClient commande = new CommandeClient();
        commande.setClientId(1L);
        commande.setLignesCommandeClient(List.of(new LigneCommandeClient(null, null, 1L, 1)));
        CommandeClientRequest response = commandeClientService.creerCommandeComplete(commande);
        
        commandeClientService.preparerCommande(response.getId());

        CommandeClient servie = commandeClientDao.servirCommande(response.getId());

        assertEquals("SERVIE", servie.getStatut());
    }

    @Test
    public void testFindAlertes_ReturnsIngredientsSousLeSeuil() {
        ingredientDao.decrementer(1.0, 450.0, 1L); // 500 - 450 = 50g

        List<Ingredient> alertes = ingredientDao.findAlertes();

        assertFalse(alertes.isEmpty(), "Il devrait y avoir au moins un ingrédient en alerte");
        boolean pateEnAlerte = alertes.stream().anyMatch(i -> i.getId() == 1L);
        assertTrue(pateEnAlerte, "La Pâte brisée doit être dans la liste des alertes");
    }

    @Test
    public void testFindFournisseurRecommande_ReturnsMoinsCher() {
        RecommandationCommande recommandation = ingredientDao.findFournisseurRecommande(1L);

        assertNotNull(recommandation);
        assertEquals("Transgourmet", recommandation.getFournisseurNom(), "Transgourmet est le moins cher pour la pâte brisée");
        assertEquals(0, BigDecimal.valueOf(0.05).compareTo(recommandation.getPrixUnitaire()), "Le prix recommandé doit être de 0.05");
    }


    @Test
    public void testRecevoirCommandeFournisseur_IncrementeStock() {
        double stockPateInitial = ingredientDao.findById(1L).getStockActuel(); // 500.0

        CommandeFournisseur cf = new CommandeFournisseur();
        cf.setFournisseurId(2L);
        cf.setLigneCommandeFournisseurs(List.of(
                new LigneCommandeFournisseur(null, 2L, 1L, 150.0, BigDecimal.valueOf(0.05))
        ));

        CommandeFournisseurRequest cfCreee = commandeFournisseurService.creerCommandeFournisseur(cf);

        commandeFournisseurDao.recevoirCommande(cfCreee.getId());

        double stockPateFinal = ingredientDao.findById(1L).getStockActuel();
        assertEquals(stockPateInitial + 150.0, stockPateFinal, "Le stock de pâte doit avoir été incrémenté de 150g");

        CommandeFournisseur commandeEnBase = commandeFournisseurDao.findById(cfCreee.getId());
        assertEquals("RECUE", commandeEnBase.getStatut());
    }
}