package fr.epf.restaurant.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dao.FournisseurDao;
import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.CommandeFournisseurRequest;
import fr.epf.restaurant.model.CommandeFournisseur;
import fr.epf.restaurant.model.Fournisseur;
import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.model.LigneCommandeFournisseur;

@Service
public class CommandeFournisseurService {
    private final CommandeFournisseurDao commandeFournisseurDao;
    private final FournisseurDao fournisseurDao;
    private final IngredientDao ingredientDao;

    public CommandeFournisseurService(CommandeFournisseurDao commandeFournisseurDao, FournisseurDao fournisseurDao,
            IngredientDao ingredientDao) {
        this.commandeFournisseurDao = commandeFournisseurDao;
        this.fournisseurDao = fournisseurDao;
        this.ingredientDao = ingredientDao;
    }

    public List<CommandeFournisseurRequest> getAllCommandes() {
        List<CommandeFournisseur> commandes = commandeFournisseurDao.findAll();
        List<CommandeFournisseurRequest> reponses = new ArrayList<>();

        for (CommandeFournisseur commande : commandes) {
            CommandeFournisseurRequest response = new CommandeFournisseurRequest();
            response.setId(commande.getId());
            response.setDateCommande(commande.getDateCommande());
            response.setStatut(commande.getStatut());
            Fournisseur fournisseur = fournisseurDao.findById(commande.getFournisseurId());
            response.setFournisseur(fournisseur);

            List<CommandeFournisseurRequest.LigneCommandeRequest> lignes = new ArrayList<>();
            if (commande.getLigneCommandeFournisseurs() != null) {
                for (LigneCommandeFournisseur ligneSaved : commande.getLigneCommandeFournisseurs()) {
                    CommandeFournisseurRequest.LigneCommandeRequest ligne =
                     new CommandeFournisseurRequest.LigneCommandeRequest();
                    Ingredient ingredient = ingredientDao.findById(ligneSaved.getIngredientId());
                    ligne.setIngredient(ingredient);
                    ligne.setQuantiteCommandee(ligneSaved.getQuantiteCommandee());
                    ligne.setPrixUnitaire(ligneSaved.getPrixUnitaire());
                    lignes.add(ligne);
                }
                response.setLignes(lignes);
            }
            reponses.add(response);
        }
        return reponses;
    }

    public CommandeFournisseurRequest getCommandeFournisseurById(Long id) {
        CommandeFournisseur commandeFournisseur = commandeFournisseurDao.findById(id);
        CommandeFournisseurRequest response = new CommandeFournisseurRequest();
        response.setId(commandeFournisseur.getId());
        response.setDateCommande(commandeFournisseur.getDateCommande());
        response.setStatut(commandeFournisseur.getStatut());
        Fournisseur fournisseur = fournisseurDao.findById(commandeFournisseur.getFournisseurId());
        response.setFournisseur(fournisseur);

        List<CommandeFournisseurRequest.LigneCommandeRequest> lignes = new ArrayList<>();
        if (commandeFournisseur.getLigneCommandeFournisseurs() != null) {
            for (LigneCommandeFournisseur ligneSaved : commandeFournisseur.getLigneCommandeFournisseurs()) {
                CommandeFournisseurRequest.LigneCommandeRequest ligne =
                 new CommandeFournisseurRequest.LigneCommandeRequest();
                Ingredient ingredient = ingredientDao.findById(ligneSaved.getIngredientId());
                ligne.setIngredient(ingredient);
                ligne.setQuantiteCommandee(ligneSaved.getQuantiteCommandee());
                ligne.setPrixUnitaire(ligneSaved.getPrixUnitaire());
                lignes.add(ligne);
            }
            response.setLignes(lignes);
        }
        return response;
    }

    public CommandeFournisseurRequest creerCommandeFournisseur(CommandeFournisseur commandeFournisseur) {
        commandeFournisseur.setDateCommande(LocalDate.now());
        commandeFournisseur.setStatut("EN_ATTENTE");

        CommandeFournisseur commandeCree = commandeFournisseurDao.create(commandeFournisseur);
        CommandeFournisseurRequest reponse = new CommandeFournisseurRequest();
        reponse.setId(commandeCree.getId());
        reponse.setDateCommande(commandeCree.getDateCommande());
        reponse.setStatut(commandeCree.getStatut());

        Fournisseur fournisseur = fournisseurDao.findById(commandeCree.getFournisseurId());
        reponse.setFournisseur(fournisseur);

        List<CommandeFournisseurRequest.LigneCommandeRequest> lignes = new ArrayList<>();
        for (LigneCommandeFournisseur ligneCommande : commandeCree.getLigneCommandeFournisseurs()) {
            CommandeFournisseurRequest.LigneCommandeRequest ligne =
            new CommandeFournisseurRequest.LigneCommandeRequest();
            Ingredient ingredient = ingredientDao.findById(ligneCommande.getIngredientId());
            ligne.setIngredient(ingredient);
            ligne.setPrixUnitaire(ligneCommande.getPrixUnitaire());
            ligne.setQuantiteCommandee(ligneCommande.getQuantiteCommandee());
            lignes.add(ligne);
        }
        reponse.setLignes(lignes);
        return reponse;
    }
}
