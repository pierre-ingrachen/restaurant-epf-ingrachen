package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CreerCommandeClientRequest;
import fr.epf.restaurant.model.CommandeClient;
import fr.epf.restaurant.model.LigneCommandeClient;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import fr.epf.restaurant.service.CommandeClientService;

@RestController
@RequestMapping("/api/commandes/client")
@CrossOrigin
public class CommandeClientController {
    private final CommandeClientDao commandeClientDao;
    private final CommandeClientService commandeClientService;

    public CommandeClientController(CommandeClientDao commandeClientDao,
        CommandeClientService commandeClientService
    ) {
        this.commandeClientDao = commandeClientDao;
        this.commandeClientService = commandeClientService;
    }

    @GetMapping()
public List<CreerCommandeClientRequest> getAllCommandes() {
    // Le contrôleur demande la liste complète et enrichie au service
    return commandeClientService.getAllCommandesCompletes();
}

    @GetMapping("/{id}")
    public List<LigneCommandeClient> getDetailsCommande(@PathVariable Long id) {
        return commandeClientDao.findById(id).getLignesCommandeClient();
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CreerCommandeClientRequest addCommandeClient(@RequestBody CommandeClient commandeClient) {
        return commandeClientService.creerCommandeComplete(commandeClient);
    }
}
