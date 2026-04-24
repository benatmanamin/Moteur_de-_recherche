package inf353;

import java.io.IOException;

import inf353.TravailDemande.Indexation;
import inf353.TravailDemande.Recherche;

public class Main {

    public static void main(String[] args) throws  InterruptedException, IOException {
        // Arg 0 = path du répertoire des documents
        // Arg 1 = path de la matrice si elle a déjà été créée (dans Resultats) 
        // Arg 2 = path du dictionnaire de la matrice en question 
        // Arg 3 = path du résultat du formatage
        // Arg 4 = path des requetes
        // Exécuter le programme dans \rtfm
        if(args.length < 5){
            System.err.println("Erreur : Manque d'arguments");
            return;
        }
        Representation representation = Indexation.indexer(new String[]{args[0], args[1], args[2]});
        Recherche.rechercher(new String[]{args[3], args[4]}, representation);

        
        
        /* long beforeTime = System.nanoTime();
        LecteurDocumentNaif.creerStopList();

        Representation representation;
        representation = new Representation(args[0]); // crée une représentation à partir du répertoire de doc entré en argument
        File matFichier = new File(args[1]);
        File dicoFichier = new File(args[2]);
        if (matFichier.isFile() && dicoFichier.isFile()) {
            MatriceCreuse MatriceCreuse = new MatriceCreuse(matFichier);
            DictionnaireCreux dictionnaireCreux = new DictionnaireCreux(args[2]);
            representation.matrice = MatriceCreuse;
            representation.dictionnaire = dictionnaireCreux;
            System.out.println(dictionnaireCreux.motIndice(0));
            System.out.println("La matrice a été recréée à partir du fichier existant");
        } else {
            representation.creerMatrice();  // crée la matrice creuse des docs
            representation.matrice.sauverDouble(args[1]);
            representation.dictionnaire.sauver(args[2]);
        }
         */
        
    }
}
