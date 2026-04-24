package inf353;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class MatriceIndexNaive implements MatriceIndex {

    public int nombreDocuments, nombreMots;
    private double matrix[][];

    public MatriceIndexNaive(int nombreDocuments, int nombreMots) {
        this.nombreDocuments = nombreDocuments;
        this.nombreMots = nombreMots;
        matrix = new double[nombreDocuments][nombreMots];
        for (int i = 0; i < nombreDocuments; i++) {
            for (int j = 0; j < nombreMots; j++)
                matrix[i][j] = 0;
        }
    }

    public MatriceIndexNaive(String path) throws IOException {
        // Ajuster en fonction de la classe LecteurDocumentNaif
        File fichier = new File(path);
        LecteurDocumentNaif lecteur = new LecteurDocumentNaif(fichier);
        if (fichier.exists()) {
            try {
                lecteur.demarrer();
                if (!lecteur.finDeSequence()) {
                    nombreDocuments = Integer.parseInt(lecteur.elementCourant());
                    lecteur.avancer();
                    if (!lecteur.finDeSequence()) {
                        nombreMots = Integer.parseInt(lecteur.elementCourant());
                        matrix = new double[nombreDocuments][nombreMots];
                        lecteur.avancer();
                        int i, j;
                        i = 0;
                        while (i != nombreDocuments) {
                            j = 0;
                            while (j != nombreMots) {
                                matrix[i][j] = Integer.parseInt(lecteur.elementCourant());
                                j = j + 1;
                                lecteur.avancer();
                            }
                            i = i + 1;
                        }
                    } else {
                        System.out.println("Dimensions incorectes");
                    }
                } else {
                    System.out.println("Fichier vide");
                }
            } catch (Exception e) {
                System.out.println("Erreur lors de la lecture du fichier");
            }
        } else {
            System.out.println("Le fichier n'existe pas dans le répertoire courant");
        }
    }

    @Override
    public void sauver(String nomDeFichier) throws FileNotFoundException {
        try (FileWriter fw = new FileWriter(nomDeFichier);
                BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write("");
            bw.append(nombreDocuments + " " + nombreMots);
            bw.append("\n");

            for (int i = 0; i != nombreDocuments; i++) {
                for (int j = 0; j != nombreMots; j++) {
                    bw.append(matrix[i][j] + " ");
                }
                bw.append("\n");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public double val(int ndoc, int nterm) {
        return matrix[ndoc][nterm];
    }

    @Override
    public void incremente(int ndoc, int nterm) {
        matrix[ndoc][nterm] = matrix[ndoc][nterm] + 1;
    }

    @Override
    public void affecte(int ndoc, int nterm, double val) {
        matrix[ndoc][nterm] = val;
    }

    // Méthodes en plus

    public void printMatrix() {
        for (int i = 0; i < nombreDocuments; i++) {
            for (int j = 0; j < nombreMots; j++)
                System.out.print(matrix[i][j] + "   ");
            System.out.println();
        }
    }

}
