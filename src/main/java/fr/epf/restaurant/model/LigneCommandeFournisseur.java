package fr.epf.restaurant.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LigneCommandeFournisseur {
    private Long id;
    private Long fournisseurId;
    private Long ingredientId;
    @JsonProperty("quantite")
    private Double quantiteCommandee;
    private BigDecimal prixUnitaire;

    public LigneCommandeFournisseur() {
    }

    public LigneCommandeFournisseur(Long id, Long fournisseurId, Long ingredientId, Double quantiteCommandee,
            BigDecimal prixUnitaire) {
        this.id = id;
        this.fournisseurId = fournisseurId;
        this.ingredientId = ingredientId;
        this.quantiteCommandee = quantiteCommandee;
        this.prixUnitaire = prixUnitaire;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public Double getQuantiteCommandee() {
        return quantiteCommandee;
    }

    public void setQuantiteCommandee(Double quantiteCommandee) {
        this.quantiteCommandee = quantiteCommandee;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
}
