package org.example.classes;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Tache {
    @Id @GeneratedValue
    private Long id;
    private String nom;
    private Date dateDebut;
    private Date dateFin;
    private double coutHoraire;

    @ManyToOne
    private Projet projet;

    @OneToMany(mappedBy = "tache")
    private List<EmployeTache> affectations;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public double getCoutHoraire() {
        return coutHoraire;
    }

    public void setCoutHoraire(double coutHoraire) {
        this.coutHoraire = coutHoraire;
    }

    public Projet getProjet() {
        return projet;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
    }

    public List<EmployeTache> getAffectations() {
        return affectations;
    }

    public void setAffectations(List<EmployeTache> affectations) {
        this.affectations = affectations;
    }
}
