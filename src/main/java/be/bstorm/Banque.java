package be.bstorm;

import java.util.ArrayList;
import java.util.List;

public class Banque {

    // Attributs
    private String nom;
    private List<Courant> comptes = new ArrayList<>();

    // Constructeurs
    public Banque(String nom) {
        this.nom = nom;
    }

    // Proprietes
    public List<Courant> getComptes() {
        return comptes;
    }

    public String getNom() {
        return nom;
    }

    public void addCompte(Courant compte) {
        comptes.add(compte);
    }

    public void removeCompte(Courant compte) {
        comptes.remove(compte);
    }

    public Courant getCompte(String numero) {
        for (Courant compte : this.comptes) {
            if (compte.getNumero().equals(numero)) {
                return compte;
            }
        }
        return null;
//        return comptes.stream().filter(compte -> compte.getNumero().equals(numero)).findFirst().orElseThrow();
    }
}
