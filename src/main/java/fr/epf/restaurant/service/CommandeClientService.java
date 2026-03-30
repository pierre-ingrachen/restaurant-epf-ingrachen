package fr.epf.restaurant.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import fr.epf.restaurant.dto.CommandeClientRequest;
import fr.epf.restaurant.dto.PreparationResultDto;
import fr.epf.restaurant.exception.StockInsuffisantException;
import fr.epf.restaurant.model.Client;
import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.model.PlatIngredient;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.model.LigneCommandeClient;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dao.ClientDao;
import fr.epf.restaurant.dao.PlatDao;

@Service
public class CommandeClientService {

    private final CommandeClientDao commandeClientDao;
    private final ClientDao clientDao;
    private final PlatDao platDao;
    private final IngredientDao ingredientDao;

    public CommandeClientService(CommandeClientDao commandeClientDao, ClientDao clientDao,
         PlatDao platDao, IngredientDao ingredientDao) {
        this.commandeClientDao = commandeClientDao;
        this.clientDao = clientDao;
        this.platDao = platDao;
        this.ingredientDao = ingredientDao;
    }

    public CommandeClientRequest creerCommandeComplete(CommandeClient commandeClient) {
        commandeClient.setDateCommande(LocalDate.now());
        commandeClient.setStatut("EN_ATTENTE");

        CommandeClient commandeCree = commandeClientDao.create(commandeClient);

        CommandeClientRequest response = new CommandeClientRequest();
        response.setId(commandeCree.getId());
        response.setDateCommande(commandeCree.getDateCommande());
        response.setStatut(commandeCree.getStatut());

        Client client = clientDao.findById(commandeCree.getClientId());
        response.setClient(client);

        List<CommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
        for (LigneCommandeClient ligneSaved : commandeCree.getLignesCommandeClient()) {
            CommandeClientRequest.LigneCommandeRequest ligneResp =
             new CommandeClientRequest.LigneCommandeRequest();
            Plat plat = platDao.findById(ligneSaved.getPlatId());
            ligneResp.setPlat(plat);
            ligneResp.setQuantite(ligneSaved.getQuantite());
            lignesResponse.add(ligneResp);
        }
        response.setLignes(lignesResponse);
        return response;
    }

    public List<CommandeClientRequest> getAllCommandesCompletes() {
        List<CommandeClient> commandes = commandeClientDao.findAll();

        List<CommandeClientRequest> reponses = new ArrayList<>();

        for (CommandeClient commande : commandes) {
            CommandeClientRequest response = new CommandeClientRequest();
            response.setId(commande.getId());
            response.setDateCommande(commande.getDateCommande());
            response.setStatut(commande.getStatut());

            Client client = clientDao.findById(commande.getClientId());
            response.setClient(client);

            List<CommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
            if (commande.getLignesCommandeClient() != null) {
                for (LigneCommandeClient ligneSaved : commande.getLignesCommandeClient()) {
                    CommandeClientRequest.LigneCommandeRequest ligneResp =
                     new CommandeClientRequest.LigneCommandeRequest();
                    Plat plat = platDao.findById(ligneSaved.getPlatId());
                    ligneResp.setPlat(plat);
                    ligneResp.setQuantite(ligneSaved.getQuantite());
                    lignesResponse.add(ligneResp);
                }
                response.setLignes(lignesResponse);
            }
            reponses.add(response);
        }
        return reponses;
    }

    @Transactional
    public PreparationResultDto preparerCommande(Long id) {
        CommandeClient commande = commandeClientDao.findById(id);
        List<LigneCommandeClient> lignes = commande.getLignesCommandeClient();
        for (LigneCommandeClient ligne : lignes) {
            double quantitePlat = ligne.getQuantite();
            Plat plat = platDao.findById(ligne.getPlatId());
            for (PlatIngredient platIngredient : plat.getIngredients()) {
                Ingredient ingredient = ingredientDao.findById(platIngredient.getIngredient().getId());
                double quantiteRequise = platIngredient.getQuantiteRequise();
                double stockActuel = ingredient.getStockActuel();
                if (stockActuel < quantiteRequise * quantitePlat) {
                    throw new StockInsuffisantException(
                        "Quantité insuffisante de " + platIngredient.getIngredient().getNom());
                }
                else {
                    ingredientDao.decrementer(quantitePlat, quantiteRequise, ingredient.getId());
                }
            }
        }
        if (commande.getStatut().equals("EN_ATTENTE")) {
            return commandeClientDao.preparerCommande(id);
        }
        else {
            return new PreparationResultDto();
        }
    }

    public CommandeClientRequest getCommandeClientById(Long id) {
        CommandeClient commandeClient = commandeClientDao.findById(id);
        CommandeClientRequest response = new CommandeClientRequest();
        response.setId(commandeClient.getId());
        response.setDateCommande(commandeClient.getDateCommande());
        response.setStatut(commandeClient.getStatut());

        Client client = clientDao.findById(commandeClient.getClientId());
        response.setClient(client);

        List<CommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
        if (commandeClient.getLignesCommandeClient() != null) {
            for (LigneCommandeClient ligneSaved : commandeClient.getLignesCommandeClient()) {
                CommandeClientRequest.LigneCommandeRequest ligneResp =
                 new CommandeClientRequest.LigneCommandeRequest();
                Plat plat = platDao.findById(ligneSaved.getPlatId());
                ligneResp.setPlat(plat);
                ligneResp.setQuantite(ligneSaved.getQuantite());
                lignesResponse.add(ligneResp);
            }
        }
        response.setLignes(lignesResponse);
        return response;
    }
}