package fr.epf.restaurant.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CommandeFournisseur {
    private Long id;
    private Long fournisseurId;
    private LocalDate dateCommande;
    private String statut;
    @JsonProperty("lignes")
    private List<LigneCommandeFournisseur> ligneCommandeFournisseurs;

    public CommandeFournisseur() {
    }

    public CommandeFournisseur(Long id, Long fournisseurId, LocalDate dateCommande, String statut,
            List<LigneCommandeFournisseur> ligneCommandeFournisseurs) {
        this.id = id;
        this.fournisseurId = fournisseurId;
        this.dateCommande = dateCommande;
        this.statut = statut;
        this.ligneCommandeFournisseurs = ligneCommandeFournisseurs;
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

    public List<LigneCommandeFournisseur> getLigneCommandeFournisseurs() {
        return ligneCommandeFournisseurs;
    }

    public void setLigneCommandeFournisseurs(List<LigneCommandeFournisseur> ligneCommandeFournisseurs) {
        this.ligneCommandeFournisseurs = ligneCommandeFournisseurs;
    }
}
