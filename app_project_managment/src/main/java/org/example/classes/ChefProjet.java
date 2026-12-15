package org.example.classes;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class ChefProjet {
    @Id @GeneratedValue
    private Long id;
    private String nom;
    private String prenom;

    @OneToMany(mappedBy = "chefProjet")
    private List<Projet> projets;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Projet> getProjets() {
        return projets;
    }

    public void setProjets(List<Projet> projets) {
        this.projets = projets;
    }

    @Override
    public String toString() {
        return "ChefProjet{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", projets=" + projets +
                '}';
    }
}
