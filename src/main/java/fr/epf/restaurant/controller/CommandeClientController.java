package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.CommandeClientDao;
import fr.epf.restaurant.dto.CommandeClientRequest;
import fr.epf.restaurant.dto.PreparationResultDto;
import fr.epf.restaurant.model.CommandeClient;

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
    public List<CommandeClientRequest> getAllCommandes() {
        return commandeClientService.getAllCommandesCompletes();
    }

    @GetMapping("/{id}")
    public CommandeClientRequest getDetailsCommande(@PathVariable Long id) {
        return commandeClientService.getCommandeClientById(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeClientRequest addCommandeClient(@RequestBody CommandeClient commandeClient) {
        return commandeClientService.creerCommandeComplete(commandeClient);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        commandeClientDao.delete(id);
    }

    @PutMapping("/{id}/preparer")
    @ResponseStatus(HttpStatus.OK)
    public PreparationResultDto preparerCommandeClient(@PathVariable Long id) {
        return commandeClientService.preparerCommande(id);
    }

    @PutMapping("/{id}/servir")
    @ResponseStatus(HttpStatus.OK)
    public CommandeClient servirCommandeClient(@PathVariable Long id) {
        return commandeClientDao.servirCommande(id);
    }
}
