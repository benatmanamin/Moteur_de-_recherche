package inf353;

import java.io.File;

public class Okapi {

    public static Representation rep;
    public int nbMots;
    public static int nombreDoc;

    public static int[] filesLength;

    public int[] df; //Tableau des documents frequency
    public double[] idfT; //ponderation globale idf
    public double[] idfP; //ponderation globale idf probabiliste ; on l'essayera plus tard

    public double avgdl; //Nombre total de mots du dico divisé par nb de documents = longueur moyenne de chaque doc

    //Remarque importante : la stoplist (intégrée au lecteurDoc) ne permet pas de compter le "vrai" nombre de mots... ? Et pareil pour |D| = longueur du document...
    public double k1 = 2; //Source: Wikipédia ; à évaluer entre 1.2 et 2
    public double b = 0.75; //Source: Wikipédia

    public static int somme = 0;

    public void calculIDF() {
        this.df = new int[nbMots];
        this.idfT = new double[nbMots];
        this.idfP = new double[nbMots];

        for (int i = 0; i < nombreDoc; i++) {
            Cellule tete = rep.matrice.tabTetes[i];
            while (tete != null) {
                df[tete.index] += 1;
                tete = tete.next;
            }
        }

        for (int k = 0; k < nbMots; k++) {
            if (df[k] > 0) {
                idfT[k] = Math.log(1 + ((nombreDoc - df[k] + 0.5) / (df[k] + 0.5)));
            } else {
                idfT[k] = 0;
            }
            if (df[k] > 0 && (nombreDoc - df[k]) > 0) {
                idfP[k] = 1 + Math.log((nombreDoc - df[k]) / df[k]);
            } else {
                idfP[k] = 0;
            }
        }
    }

    public static void filesLength() { //Possibilité de faire ce calcul directement dans la méthode créerMatrice() de la classe Représentation
        filesLength = new int[nombreDoc];
        int indexLigne = 0;
        for (File file : rep.files) {
            if (indexLigne == nombreDoc) {
                break;
            }
            try {
                LecteurDocumentNaif lecteur = new LecteurDocumentNaif(file);
                lecteur.demarrer();
                int nbMots = 0;
                while (!lecteur.finDeSequence()) {
                    lecteur.avancer();
                    nbMots++;
                }
                filesLength[indexLigne] = nbMots;
                somme += nbMots;
            } catch (Exception e) {
                System.err.println(indexLigne);
                e.printStackTrace();
            }
            indexLigne = indexLigne + 1;
        }
    }

    public Okapi(Representation rep) {
        this.rep = rep;
        this.nbMots = rep.dictionnaire.nbMots();
        this.nombreDoc = rep.nombreDoc;

        filesLength();
        this.avgdl = somme / nombreDoc;
        calculIDF();

        int i = 0;
        while (i != nombreDoc) {
            Cellule c = rep.matrice.tabTetes[i];
            while (c != null) {
                double den = c.value + k1 * (1 - b + b * filesLength[i] / avgdl);
                c.value = (c.value * k1 + 1) * idfP[c.index] / den;
                c = c.next;
            }
            i++;
        }
    }

}
