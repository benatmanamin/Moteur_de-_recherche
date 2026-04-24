package inf353;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Requete {
    
    public Requete(MatriceCreuse matrice, Dictionnaire dico, String requete) throws IOException {
        matrice.tabTetes[matrice.lignes - 1] = null;
        try (FileWriter fw = new FileWriter("FichierRequete"); // Crée un fichier txt qui stocke la requête car le
                                                               // lecteur ne lit que des fichiers
                BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(requete);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        File FichierRequete = new File("FichierRequete");
        LecteurDocumentNaif lecteur = new LecteurDocumentNaif(FichierRequete);
        if (FichierRequete.exists()) {
            try {
                lecteur.demarrer();

                while (!lecteur.finDeSequence()) {
                    if (dico.contient(lecteur.elementCourant())) { // si le mot existe dans le dictionnaire creux alors
                                                                   // on l'ajoute à la requete
                        int s = dico.indiceMot(lecteur.elementCourant()); // je récupère la signature du mot
                        matrice.incremente(matrice.lignes - 1, s);
                    }
                    lecteur.avancer();
                    
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("FichierRequete n'existe pas");
        }
    }
}
