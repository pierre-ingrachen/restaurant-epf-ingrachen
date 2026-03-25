package fr.epf.restaurant.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.epf.restaurant.dao.CommandeFournisseurDao;
import fr.epf.restaurant.model.CommandeFournisseur;

import java.util.List;

@RestController
@RequestMapping("/api/commandes/fournisseur")
@CrossOrigin
public class CommandeFournisseurController {
    private final CommandeFournisseurDao commandeFournisseurDao;

    public CommandeFournisseurController(CommandeFournisseurDao commandeFournisseurDao) {
        this.commandeFournisseurDao = commandeFournisseurDao;
    }

    @GetMapping()
    public List<CommandeFournisseur> getAllCommandes() {
        return commandeFournisseurDao.findAll();
    }
}
