package fr.epf.restaurant.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.dto.CommandeFournisseurRequest;
import fr.epf.restaurant.model.CommandeFournisseur;
import fr.epf.restaurant.service.CommandeFournisseurService;

import java.util.List;

@RestController
@RequestMapping("/api/commandes/fournisseur")
@CrossOrigin
public class CommandeFournisseurController {
    private final CommandeFournisseurDao commandeFournisseurDao;
    private final CommandeFournisseurService commandeFournisseurService;

    public CommandeFournisseurController(CommandeFournisseurDao commandeFournisseurDao,
         CommandeFournisseurService commandeFournisseurService) {
        this.commandeFournisseurDao = commandeFournisseurDao;
        this.commandeFournisseurService = commandeFournisseurService;
    }

    @GetMapping()
    public List<CommandeFournisseurRequest> getAllCommandes() {
        return commandeFournisseurService.getAllCommandes();
    }

    @GetMapping("/{id}")
    public CommandeFournisseurRequest getCommandeFournisseurById(@PathVariable Long id) {
        return commandeFournisseurService.getCommandeFournisseurById(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeFournisseurRequest addCommandeFournisseur(@RequestBody CommandeFournisseur commandeFournisseur) {
        return commandeFournisseurService.creerCommandeFournisseur(commandeFournisseur);
    }

    @PutMapping("/{id}/envoyer")
    @ResponseStatus(HttpStatus.OK)
    public CommandeFournisseurRequest envoyerCommandeFournisseur(@PathVariable Long id) {
        commandeFournisseurDao.envoyerCommande(id);
        return commandeFournisseurService.getCommandeFournisseurById(id);
    }

    @PutMapping("/{id}/recevoir")
    @ResponseStatus(HttpStatus.OK)
    public CommandeFournisseurRequest recevoirCommandeFournisseur(@PathVariable Long id) {
        commandeFournisseurDao.recevoirCommande(id);
        return commandeFournisseurService.getCommandeFournisseurById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        commandeFournisseurDao.delete(id);
    }
}
