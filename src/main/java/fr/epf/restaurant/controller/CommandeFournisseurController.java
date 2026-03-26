package fr.epf.restaurant.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
    public List<CommandeFournisseur> getAllCommandes() {
        return commandeFournisseurDao.findAll();
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeFournisseurRequest addCommandeFournisseur(@RequestBody CommandeFournisseur commandeFournisseur) {
        return commandeFournisseurService.creerCommandeFournisseur(commandeFournisseur);
    }
}
