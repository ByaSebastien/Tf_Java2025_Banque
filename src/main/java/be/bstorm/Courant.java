package be.bstorm;

import java.util.Objects;

public class Courant {

    // Attributs
    private String numero;
    private int solde;
    private int ligneDeCredit;
    private Personne titulaire;

    // Constructeurs
    public Courant() {}

    public Courant(String numero, int solde, Personne titulaire) {
        this();
        this.setNumero(numero);
        this.setSolde(solde);
        this.setTitulaire(titulaire);
    }

    public Courant(String numero, int solde, int ligneDeCredit, Personne titulaire) {
        this(numero,solde,titulaire);
        this.setLigneDeCredit(ligneDeCredit);
    }

    // Propriété (encapsulation)
    public String getNumero() {
        return this.numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public int getSolde() {
        return this.solde;
    }

    public void setSolde(int solde) {
        this.solde = solde;
    }

    public int getLigneDeCredit() {
        return this.ligneDeCredit;
    }

    public void setLigneDeCredit(int ligneDeCredit) {
        if ( ligneDeCredit < 0 ) {
            System.out.println("Impossible de set une ligne de credit negative");
            return;
        }
        this.ligneDeCredit = ligneDeCredit;
    }

    public Personne getTitulaire() {
        return this.titulaire;
    }

    public void setTitulaire(Personne titulaire) {
        this.titulaire = titulaire;
    }

    // Methodes
    public void depot(int montant) {
        if( montant < 0 ){
            System.out.println("Montant negatif");
            return;
        }
//        this.solde = this.solde + montant;
//        this.solde += montant;
        this.setSolde(this.getSolde() + montant);
    }

    public void retrait(int montant) {
        if( montant < 0 ){
            System.out.println("Montant negatif");
            return;
        }
        if( this.solde + this.ligneDeCredit < montant ){
            System.out.println("Solde insufisant");
            return;
        }
        this.setSolde(this.getSolde() - montant);
    }
}
