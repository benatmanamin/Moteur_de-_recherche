package inf353;

public class ProduitPondG { // Produit scalaire d'une ligne de la matrice par le nombre d'occurrences de
    // chaque mot dans la requête

    private MatriceCreuse matrice;
    private int ligneReq;
    private double[] t;
    public double[] scores;
    public Cellule teteRequete;
    public static int nbMots;

    public double produitLigne(int ligneDoc) { // Calcul du produit scalaire d'un seul document

        double somme = 0;
        Cellule c = teteRequete;

        while (c != null) {
            int index = c.index; // Index / signature du mot i
            double value = c.value; // Nombre d'occurrences du mot i dans la requête

            double d = matrice.val(ligneDoc, index)*t[index]; // Nombre d'occurrences du mot i dans le document

            double n = value * d;
            somme = somme + n;

            c = c.next;
        }
        return somme;
    }

    public void produitEntier() { // Calcul du produit scalaire de tous les documents, sauvegarde des résultats
        // dans le tableau scores
        int i = 0;
        while (i != ligneReq - 1) {
            scores[i] = produitLigne(i);
            i++;
        }
    }

    public ProduitPondG(MatriceCreuse matrice, double[] t) { // On récupère la matrice creuse une fois créée + avec la requête
        // ajoutée à la fin.
        this.t = t;
        this.matrice = matrice;
        this.ligneReq = matrice.lignes; // L'indice de la dernière ligne
        this.teteRequete = matrice.tabTetes[ligneReq - 1];
        this.scores = new double[matrice.lignes - 1];
        produitEntier();
    }

}
