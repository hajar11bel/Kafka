package ma.formation.jms.kafkabroker.model;

public class Commande {

    private String id;
    private String produit;
    private Integer quantite;

    public Commande() {
    }

    public Commande(String id, String produit, Integer quantite) {
        this.id = id;
        this.produit = produit;
        this.quantite = quantite;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProduit() {
        return produit;
    }

    public void setProduit(String produit) {
        this.produit = produit;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    @Override
    public String toString() {
        return "Commande[id=" + id
                + ", produit=" + produit
                + ", quantite=" + quantite + "]";
    }
}
