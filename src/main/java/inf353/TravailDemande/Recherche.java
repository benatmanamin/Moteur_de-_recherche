package inf353.TravailDemande;

import inf353.Formatage;
import inf353.Representation;

public class Recherche {
    public static void rechercher(String args[], Representation representation){
        long time = System.nanoTime();
        Formatage.format(representation, args[0], args[1]);
        time = System.nanoTime() - time;
        time *= Math.pow(10, -9);
        System.out.println("La recherche s'exécute en " + time + " secondes");
        
    }
}
