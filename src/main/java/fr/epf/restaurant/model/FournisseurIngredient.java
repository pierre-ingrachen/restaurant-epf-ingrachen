package fr.epf.restaurant.model;

import java.math.BigDecimal;

public class FournisseurIngredient {
    private Ingredient ingredient;
    private BigDecimal prix;

    public FournisseurIngredient() {
    }

    public FournisseurIngredient(Ingredient ingredient, BigDecimal prix) {
        this.ingredient = ingredient;
        this.prix = prix;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }
}
