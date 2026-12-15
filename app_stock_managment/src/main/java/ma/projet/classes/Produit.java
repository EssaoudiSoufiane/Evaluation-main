package ma.projet.classes;

import jakarta.persistence.*;

@NamedQuery(
        name = "Produit.findByPrixMin",
        query = "SELECT p FROM Produit p WHERE p.prix > :min"
)
@Entity
public class Produit {
    @Id @GeneratedValue
    private int id;
    private String reference;
    private float prix;

    @ManyToOne
    private Categorie categorie;

    // Getters, setters, toString...


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public float getPrix() {
        return prix;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", reference='" + reference + '\'' +
                ", prix=" + prix +
                ", categorie=" + categorie +
                '}';
    }


}
