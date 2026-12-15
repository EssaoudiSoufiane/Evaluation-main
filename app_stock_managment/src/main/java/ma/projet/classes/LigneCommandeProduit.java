package ma.projet.classes;

import jakarta.persistence.*;

@Entity
public class LigneCommandeProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int quantite;
    private float prix;

    @ManyToOne
    private Produit produit;

    @ManyToOne
    private Commande commande;

    public LigneCommandeProduit() {}

    public LigneCommandeProduit(Produit produit, Commande commande, int quantite, float prix) {
        this.produit = produit;
        this.commande = commande;
        this.quantite = quantite;
        this.prix = prix;
    }

    public int getId() { return id; }
    public int getQuantite() { return quantite; }
    public float getPrix() { return prix; }
    public Produit getProduit() { return produit; }
    public Commande getCommande() { return commande; }

    public void setQuantite(int quantite) { this.quantite = quantite; }
    public void setPrix(float prix) { this.prix = prix; }
    public void setProduit(Produit produit) { this.produit = produit; }
    public void setCommande(Commande commande) { this.commande = commande; }

    @Override
    public String toString() {
        return "LigneCommandeProduit{" +
                "produit=" + produit.getReference() +
                ", prix=" + prix +
                ", quantite=" + quantite +
                '}';
    }
}
