package inf353;

public class ProduitScalaire { // Produit scalaire d'une ligne de la matrice par le nombre d'occurrences de
                               // chaque mot dans la requête

    private MatriceCreuse matrice;
    public double[] scores;
    public Cellule teteRequete;

    public double somme(int i){
        Cellule c = teteRequete;
        double result = 0;
        while (c != null) {
            result += matrice.val(i, c.index) * c.value;
            c = c.next;
        }
        return result;
    }

    public void sommeTotale(){
        for(int i =0; i < matrice.lignes - 1; i++){
            scores[i] = somme(i);
        }        
    }


    public ProduitScalaire(MatriceCreuse matriceCreuse){
        this.matrice = matriceCreuse;
        scores = new double[matriceCreuse.lignes - 1]; 
        teteRequete = matriceCreuse.tabTetes[matriceCreuse.lignes - 1];
        sommeTotale();
    }

}
