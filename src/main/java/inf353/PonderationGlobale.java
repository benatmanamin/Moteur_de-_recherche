package inf353;

public class PonderationGlobale{
    private MatriceCreuse matrice;
    private int nombreDoc;
    private int nbMots;
    public double p[];
    public double t[];
    public int df[]; 

    public PonderationGlobale(MatriceCreuse matrice,int nbMots, int nombreDoc){
        this.nombreDoc = nombreDoc;
        this.nbMots = nbMots;
        this.matrice = matrice;
        df = new int[nbMots];
        this.t = new double[nbMots];
        this.p = new double[nbMots];

        for (int i = 0; i < nombreDoc; i++) {
            Cellule tete = matrice.tabTetes[i];
            while (tete != null) {
                df[tete.index] += 1;
                tete = tete.next;
            }
        }
    }

    public void PonderationGlobaleP() { 
        this.p = new double[nbMots];
        for(int k = 0; k < nbMots;k++){
            if (df[k] > 0 && (nombreDoc - df[k]) > 0) {
                p[k] = Math.log(1 + ((nombreDoc - df[k] + 0.5) / (df[k] + 0.5)));
            } else {
                p[k] = 0;
            }
        }
    }

    public void PonderationGlobaleT() { 
        this.t = new double[nbMots];
        for (int k = 0; k < nbMots; k++) {
            if (df[k] > 0) {
                t[k] = 1 + Math.log((double) nombreDoc / df[k]);
            } else {
                t[k] = 0;
            }
        }
    }
}
