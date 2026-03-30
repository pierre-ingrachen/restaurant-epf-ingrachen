package fr.epf.restaurant.controller;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.model.Ingredient;
import fr.epf.restaurant.model.RecommandationCommande;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/ingredients")
@CrossOrigin
public class IngredientController {
    private final IngredientDao ingredientDao;

    public IngredientController(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }

    @GetMapping()
    public List<Ingredient> getAllIngredients() {
        return ingredientDao.findAll();
    }

    @GetMapping("/alertes")
    public List<Ingredient> getAlertes() {
        return ingredientDao.findAlertes();
    }

    @GetMapping("/{id}/prix")
    public List<RecommandationCommande> getCatalogueById(@PathVariable Long id) {
        return ingredientDao.findPrixByIngredientId(id);
    }

    @GetMapping("/{id}/recommandation")
    public RecommandationCommande getRecommandation(@PathVariable Long id) {
        return ingredientDao.findFournisseurRecommande(id);
    }
}
