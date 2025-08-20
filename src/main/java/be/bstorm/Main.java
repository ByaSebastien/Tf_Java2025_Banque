package be.bstorm;

import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Personne renaud = new Personne("Dubois", "Renaud", LocalDate.of(1996,6,3));
        Courant compteCourant = new Courant("123",100,50,renaud);
        Personne renaud2 = new Personne("Dubois", "Renaud", LocalDate.of(1996,6,3));
        Courant compteCourant2 = new Courant("456",100,50,renaud);
        Personne roger = new Personne("Rabbit", "Roger", LocalDate.of(1996,6,3));
        Courant compteCourant3 = new Courant("789",100,50,roger);


        compteCourant.depot(150);
        compteCourant.retrait(250);

        Banque belfius = new Banque("Belfius");

        belfius.addCompte(compteCourant);
        belfius.addCompte(compteCourant2);
        belfius.addCompte(compteCourant3);

//        List<Courant> courants = new ArrayList<>();
//        Map<String,Courant> courantMap = new HashMap<>();
//        Set<Courant> courantSet = new HashSet<>();

//        courants.add(compteCourant);
//        courants.add(new Courant("456",100,50,renaud));
//        courants.add(new Courant("789",100,50,renaud));
//
//        for(Courant courant : courants){
//            System.out.println(courant.getNumero());
//        }

//        courantSet.add(compteCourant);
//        courantSet.add(new Courant("123",100,50,renaud));
//        courantSet.add(new Courant("456",100,50,renaud));
//        courantSet.add(new Courant("789",100,50,renaud));
//
//        courantMap.put(compteCourant.getNumero(),compteCourant);
//        courantMap.put("456",new Courant("456",100,50,renaud));
//        courantMap.put("789",new Courant("789",100,50,renaud));
//
//        for(Map.Entry<String,Courant> c : courantMap.entrySet()) {
//            System.out.println(c.getKey() + " : " + c.getValue());
//        }
//
//        System.out.println(courantMap.get("456").getNumero());
    }
}