package fr.epf.restaurant.dto;

import java.util.List;

public class CreerCommandeClientRequest {
    private Long clientId;
    private List<LigneCommandeRequest> lignes;

    public CreerCommandeClientRequest(Long clientId, List<LigneCommandeRequest> lignes) {
        this.clientId = clientId;
        this.lignes = lignes;
    }

    public CreerCommandeClientRequest() {
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public List<LigneCommandeRequest> getLignes() {
        return lignes;
    }

    public void setLignes(List<LigneCommandeRequest> lignes) {
        this.lignes = lignes;
    }

    public static class LigneCommandeRequest {
        private Long platId;
        private Integer quantite;
        public LigneCommandeRequest() {
        }
        public LigneCommandeRequest(Long platId, Integer quantite) {
            this.platId = platId;
            this.quantite = quantite;
        }
        public Long getPlatId() {
            return platId;
        }
        public void setPlatId(Long platId) {
            this.platId = platId;
        }
        public Integer getQuantite() {
            return quantite;
        }
        public void setQuantite(Integer quantite) {
            this.quantite = quantite;
        }
    }
}
