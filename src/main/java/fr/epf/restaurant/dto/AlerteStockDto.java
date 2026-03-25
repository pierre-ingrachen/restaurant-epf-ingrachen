package fr.epf.restaurant.dto;

public class AlerteStockDto {
    private Long ingredientId;
    private String ingredientNom;
    private Double stockActuel;
    private Double quantiteACommander;

    public AlerteStockDto() {
    }

    public AlerteStockDto(Long ingredientId, String ingredientNom, Double stockActuel, Double quantiteACommander) {
        this.ingredientId = ingredientId;
        this.ingredientNom = ingredientNom;
        this.stockActuel = stockActuel;
        this.quantiteACommander = quantiteACommander;
    }

    public Long getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(Long ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getIngredientNom() {
        return ingredientNom;
    }

    public void setIngredientNom(String ingredientNom) {
        this.ingredientNom = ingredientNom;
    }

    public Double getStockActuel() {
        return stockActuel;
    }

    public void setStockActuel(Double stockActuel) {
        this.stockActuel = stockActuel;
    }

    public Double getQuantiteACommander() {
        return quantiteACommander;
    }

    public void setQuantiteACommander(Double quantiteACommander) {
        this.quantiteACommander = quantiteACommander;
    }
}
