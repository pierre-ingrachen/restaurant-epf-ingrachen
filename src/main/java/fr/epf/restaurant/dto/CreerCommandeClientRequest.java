package fr.epf.restaurant.dto;

import java.time.LocalDate;
import java.util.List;

import fr.epf.restaurant.model.Client;
import fr.epf.restaurant.model.Plat;

public class CreerCommandeClientRequest {
    private Long id;
    private Client client;
    private LocalDate dateCommande;
    private String statut;
    private List<LigneCommandeRequest> lignes;

    public CreerCommandeClientRequest() {
    }

    public CreerCommandeClientRequest(Long id, Client client, LocalDate dateCommande, String statut,
            List<LigneCommandeRequest> lignes) {
        this.id = id;
        this.client = client;
        this.dateCommande = dateCommande;
        this.statut = statut;
        this.lignes = lignes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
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
        private Plat plat;
        private Integer quantite;
        public LigneCommandeRequest() {
        }
        public LigneCommandeRequest(Plat plat, Integer quantite) {
            this.plat = plat;
            this.quantite = quantite;
        }
        public Plat getPlat() {
            return plat;
        }
        public void setPlat(Plat plat) {
            this.plat = plat;
        }
        public Integer getQuantite() {
            return quantite;
        }
        public void setQuantite(Integer quantite) {
            this.quantite = quantite;
        }
    }
}
