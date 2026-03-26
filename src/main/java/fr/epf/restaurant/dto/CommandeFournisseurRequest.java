package fr.epf.restaurant.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import fr.epf.restaurant.model.Fournisseur;
import fr.epf.restaurant.model.Ingredient;

public class CommandeFournisseurRequest {
    private long id;
    private Fournisseur fournisseur;
    private LocalDate dateCommande;
    private String statut;
    private List<LigneCommandeRequest> lignes;

    public CommandeFournisseurRequest() {
    }

    public CommandeFournisseurRequest(long id, Fournisseur fournisseur, LocalDate dateCommande, String statut,
            List<LigneCommandeRequest> lignes) {
        this.id = id;
        this.fournisseur = fournisseur;
        this.dateCommande = dateCommande;
        this.statut = statut;
        this.lignes = lignes;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Fournisseur getFournisseur() {
        return fournisseur;
    }

    public void setFournisseur(Fournisseur fournisseur) {
        this.fournisseur = fournisseur;
    }

    public LocalDate getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDate dateCommande) {
        this.dateCommande = dateCommande;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public List<LigneCommandeRequest> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeRequest> lignes) {
        this.lignes = lignes;
    }

    public static class LigneCommandeRequest {
        private Ingredient ingredient;
        private Double quantiteCommandee;
        private BigDecimal prixUnitaire;

        public LigneCommandeRequest() {
        }

        public LigneCommandeRequest(Ingredient ingredient, Double quantiteCommandee, BigDecimal prixUnitaire) {
            this.ingredient = ingredient;
            this.quantiteCommandee = quantiteCommandee;
            this.prixUnitaire = prixUnitaire;
        }

        public Ingredient getIngredient() {
            return ingredient;
        }

        public void setIngredient(Ingredient ingredient) {
            this.ingredient = ingredient;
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
}