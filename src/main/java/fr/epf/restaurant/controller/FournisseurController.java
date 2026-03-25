package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.FournisseurDao;
import fr.epf.restaurant.model.Fournisseur;
import fr.epf.restaurant.model.PrixIngredient;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/fournisseurs")
@CrossOrigin
public class FournisseurController {
    private final FournisseurDao fournisseurDao;

    public FournisseurController(FournisseurDao fournisseurDao) {
        this.fournisseurDao = fournisseurDao;
    }

    @GetMapping()
    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurDao.findAll();
    }

    @GetMapping("/{id}/catalogue")
    public List<PrixIngredient> getCatalogueById(@PathVariable Long id) {
        return fournisseurDao.findCatalogueById(id);
    }
}
