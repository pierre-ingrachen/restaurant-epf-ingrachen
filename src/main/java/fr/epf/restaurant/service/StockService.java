package fr.epf.restaurant.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import fr.epf.restaurant.dao.IngredientDao;
import fr.epf.restaurant.dto.AlerteStockDto;
import fr.epf.restaurant.model.Ingredient;

@Service
public class StockService {
    private IngredientDao ingredientDao;

    public StockService(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }

    public List<AlerteStockDto> getAlertes(Long commandeId) {
        List<Ingredient> ingredientsAlertes = ingredientDao.findAlertes();
        List<AlerteStockDto> listeAlertes = new ArrayList<>();
        for (Ingredient ingredient : ingredientsAlertes) {
            AlerteStockDto alerte = new AlerteStockDto();
            alerte.setIngredient(ingredient);
            alerte.setStockActuel(ingredient.getStockActuel());
            alerte.setSeuilAlerte(ingredient.getSeuilAlerte());
            alerte.setCommandeFournisseurId(commandeId);
        }
        return listeAlertes;
    }
}
