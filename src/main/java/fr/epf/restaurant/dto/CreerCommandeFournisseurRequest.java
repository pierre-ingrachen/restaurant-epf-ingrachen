package fr.epf.restaurant.dto;

import java.util.List;

public class CreerCommandeFournisseurRequest {
    private long fournisseurId;
    private List<LigneCommandeRequest> lignes;

    public CreerCommandeFournisseurRequest() {
    }

    public CreerCommandeFournisseurRequest(long fournisseurId, List<LigneCommandeRequest> lignes) {
        this.fournisseurId = fournisseurId;
        this.lignes = lignes;
    }

    public long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public List<LigneCommandeRequest> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeRequest> lignes) {
        this.lignes = lignes;
    }

    public static class LigneCommandeRequest {
        private long ingredientId;
        private Integer quantite;
        private double prixUnitaire;

        public LigneCommandeRequest() {
        }

        public LigneCommandeRequest(long ingredientId, Integer quantite, double prixUnitaire) {
            this.ingredientId = ingredientId;
            this.quantite = quantite;
            this.prixUnitaire = prixUnitaire;
        }

        public long getIngredientId() {
            return ingredientId;
        }

        public void setIngredientId(long ingredientId) {
            this.ingredientId = ingredientId;
        }

        public Integer getQuantite() {
            return quantite;
        }


        public void setQuantite(Integer quantite) {
            this.quantite = quantite;
        }

        public double getPrixUnitaire() {
            return prixUnitaire;
        }

        public void setPrixUnitaire(double prixUnitaire) {
            this.prixUnitaire = prixUnitaire;
        }
    }
}