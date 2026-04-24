package inf353.TravailDemande;

import java.io.File;

import inf353.DictionnaireCreux;
import inf353.LecteurDocumentNaif;
import inf353.MatriceCreuse;
import inf353.Representation;

public class Indexation { // ! Programme principale pour l'indéxation
    public static Representation indexer(String args[]) {
        // args 0 : Repertoire du corpus
        // args 1 : Fichier de la matrice
        // args 2 : Fichier pour le dico
        if (args.length < 3) {
            System.err.println("Erreur Indexation : Manque d'arguments");
        }

        long time = System.nanoTime();
        LecteurDocumentNaif.creerStopList();
        Representation representation = new Representation(args[0]);
        File matFichier = new File(args[1]);
        File dicoFichier = new File(args[2]);
        if (matFichier.isFile() && dicoFichier.isFile()) { // Pas besoin de réindexer
            try {
                MatriceCreuse MatriceCreuse = new MatriceCreuse(matFichier);
                DictionnaireCreux dictionnaireCreux = new DictionnaireCreux(args[2]);
                representation.matrice = MatriceCreuse;
                representation.dictionnaire = dictionnaireCreux;
                System.out.println("La matrice a été recréée à partir du fichier existant");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }else{ // Doit tout indexer
            try {
                representation.creerMatrice();  
                representation.matrice.sauver(args[1]);
                representation.dictionnaire.sauver(args[2]);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }            
        }
        time = System.nanoTime() - time;
        time *= Math.pow(10, -9);
        System.out.println("L'indéxation s'exécute en " + time + " secondes");
        
        return representation;
    }
}
