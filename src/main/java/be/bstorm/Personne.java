package be.bstorm;

import java.time.LocalDate;

public class Personne {

    // Attributs
    private String nom;
    private String prenom;
    private LocalDate ddn;

    // Constructeurs
    public Personne() {}

    public Personne(String nom, String prenom, LocalDate ddn) {
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setDdn(ddn);
    }

    // Proprietes
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public LocalDate getDdn() {
        return ddn;
    }

    public void setDdn(LocalDate ddn) {
        this.ddn = ddn;
    }
}
