package fr.epf.restaurant.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import fr.epf.restaurant.dto.CreerCommandeClientRequest;
import fr.epf.restaurant.model.Client;
import fr.epf.restaurant.model.Plat;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.LigneCommandeClient;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dao.ClientDao;
import fr.epf.restaurant.dao.PlatDao;

@Service
public class CommandeClientService {

    private final CommandeClientDao commandeClientDao;
    private final ClientDao clientDao;
    private final PlatDao platDao;

    public CommandeClientService(CommandeClientDao commandeClientDao, ClientDao clientDao, PlatDao platDao) {
        this.commandeClientDao = commandeClientDao;
        this.clientDao = clientDao;
        this.platDao = platDao;
    }

    public CreerCommandeClientRequest creerCommandeComplete(CommandeClient commandeClient) {
        CommandeClient entity = new CommandeClient();
        entity.setClientId(commandeClient.getClientId());
        entity.setDateCommande(LocalDate.now());
        entity.setStatut("EN_ATTENTE");

        List<LigneCommandeClient> lignesEntity = new ArrayList<>();
        for (LigneCommandeClient ligneReq : commandeClient.getLignesCommandeClient()) {
            LigneCommandeClient ligne = new LigneCommandeClient();
            ligne.setPlatId(ligneReq.getPlatId());
            ligne.setQuantite(ligneReq.getQuantite());
            lignesEntity.add(ligne);
        }
        entity.setLignesCommandeClient(lignesEntity);

        CommandeClient savedEntity = commandeClientDao.create(entity);

        CreerCommandeClientRequest response = new CreerCommandeClientRequest();
        response.setId(savedEntity.getId());
        response.setDateCommande(savedEntity.getDateCommande());
        response.setStatut(savedEntity.getStatut());

        Client client = clientDao.findById(savedEntity.getClientId());
        response.setClient(client);


        List<CreerCommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
        for (LigneCommandeClient ligneSaved : savedEntity.getLignesCommandeClient()) {
            CreerCommandeClientRequest.LigneCommandeRequest ligneResp =
            new CreerCommandeClientRequest.LigneCommandeRequest();
            Plat plat = platDao.findById(ligneSaved.getPlatId());
            ligneResp.setPlat(plat);
            ligneResp.setQuantite(ligneSaved.getQuantite());
            lignesResponse.add(ligneResp);
        }
        response.setLignes(lignesResponse);
        return response;
    }

    // Dans CommandeClientService.java

public List<CreerCommandeClientRequest> getAllCommandesCompletes() {
    // 1. Récupérer toutes les entités brutes depuis la base de données
    List<CommandeClient> commandesBrutes = commandeClientDao.findAll();
    // Initialiser la liste qui sera renvoyée à la fin
    List<CreerCommandeClientRequest> reponses = new ArrayList<>();

    // 2. Boucler sur chaque commande pour la transformer
    for (CommandeClient entity : commandesBrutes) {
        CreerCommandeClientRequest response = new CreerCommandeClientRequest();
        response.setId(entity.getId());
        response.setDateCommande(entity.getDateCommande());
        response.setStatut(entity.getStatut());

        // Récupération du Client pour cette commande
        Client client = clientDao.findById(entity.getClientId());
        response.setClient(client);

        // Récupération des Plats pour cette commande
        List<CreerCommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
        // Sécurité au cas où la liste des lignes serait null
        if (entity.getLignesCommandeClient() != null) {
            for (LigneCommandeClient ligneSaved : entity.getLignesCommandeClient()) {
                CreerCommandeClientRequest.LigneCommandeRequest ligneResp =
                 new CreerCommandeClientRequest.LigneCommandeRequest();
                Plat plat = platDao.findById(ligneSaved.getPlatId());
                ligneResp.setPlat(plat);
                ligneResp.setQuantite(ligneSaved.getQuantite());
                lignesResponse.add(ligneResp);
            }
        }
        response.setLignes(lignesResponse);

        // Ajouter l'objet complet à la liste finale
        reponses.add(response);
    }

    // 3. Renvoyer la liste complète
    return reponses;
}
}