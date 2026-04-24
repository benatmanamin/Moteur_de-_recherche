package inf353;

public class ntcnnn {

    private double[] t;
    private double[] p;
    private MatriceCreuse matrice;
    private int ligneReq;
    public double[] scores;
    public Cellule teteRequete;

    public double produitLigne(int ligneDoc) { // Calcul du produit scalaire d'un seul document

        double somme = 0;
        Cellule c = teteRequete;

        while (c != null) {
            int index = c.index; // Index / signature du mot i
            double value = c.value; // Nombre d'occurrences du mot i dans la requête

            double d = matrice.val(ligneDoc, index)*t[index]*p[index]; // Nombre d'occurrences du mot i dans le document
            somme = somme + value * d;

            c = c.next;
        }
        return somme;
    }

    public double SumTermDoc(int ligneDoc) {
        double somme = 0;
        Cellule c = matrice.tabTetes[ligneDoc];
        while (c != null) {
            double value = c.value;
            somme = somme + Math.pow(value, 2);
            c = c.next;
        }
        return Math.sqrt(somme);
    }

    public double SumTermReq(int ligneDoc) {
        double somme = 0;
        Cellule c = matrice.tabTetes[matrice.lignes - 1];
        while (c != null) {
            double value = c.value;
            somme = somme + Math.pow(value, 2);
            c = c.next;
        }
        return Math.sqrt(somme);
    }

    public double NormCosDoc(int ligneDoc) {
        double normeDocument = SumTermDoc(ligneDoc);
        double normeRequete = SumTermReq(ligneReq);

        if (normeDocument == 0 || normeRequete == 0) {
            System.out.println("Document " + ligneDoc + " ou requête vide, norme 0.");
            return 0; // Éviter division par zéro
        }
        return produitLigne(ligneDoc) / (normeDocument * normeRequete);    }

    public void produitEntier() { // Calcul du produit scalaire de tous les documents, sauvegarde des résultats
        // dans le tableau scores
        for (int i = 0; i < scores.length; i++) { // Limite la boucle à scores.length
            scores[i] = NormCosDoc(i);
        }
    }

    public ntcnnn(MatriceCreuse matrice, double[] t, double[] p) {
        this.t = t;
        this.p = p;
        this.matrice = matrice;
        this.ligneReq = matrice.lignes;
        this.teteRequete = matrice.tabTetes[ligneReq-1];
        this.scores = new double[matrice.lignes - 1];
        produitEntier();
    }
}