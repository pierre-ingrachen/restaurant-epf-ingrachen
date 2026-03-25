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

    public List<CreerCommandeClientRequest> getAllCommandesCompletes() {
        List<CommandeClient> commandesBrutes = commandeClientDao.findAll();

        List<CreerCommandeClientRequest> reponses = new ArrayList<>();

        for (CommandeClient entity : commandesBrutes) {
            CreerCommandeClientRequest response = new CreerCommandeClientRequest();
            response.setId(entity.getId());
            response.setDateCommande(entity.getDateCommande());
            response.setStatut(entity.getStatut());

            Client client = clientDao.findById(entity.getClientId());
            response.setClient(client);

            List<CreerCommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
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
            reponses.add(response);
        }
        return reponses;
    }

    public CreerCommandeClientRequest getCommandeClientById(Long id) {
        CommandeClient commandeClient = commandeClientDao.findById(id);
        CreerCommandeClientRequest response = new CreerCommandeClientRequest();
        response.setId(commandeClient.getId());
        response.setDateCommande(commandeClient.getDateCommande());
        response.setStatut(commandeClient.getStatut());

        Client client = clientDao.findById(commandeClient.getClientId());
        response.setClient(client);

        List<CreerCommandeClientRequest.LigneCommandeRequest> lignesResponse = new ArrayList<>();
        if (commandeClient.getLignesCommandeClient() != null) {
            for (LigneCommandeClient ligneSaved : commandeClient.getLignesCommandeClient()) {
                CreerCommandeClientRequest.LigneCommandeRequest ligneResp =
                 new CreerCommandeClientRequest.LigneCommandeRequest();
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