package inf353;

public class PonderationLocale {

    public static void ponderationDocument_M(MatriceCreuse matrix) {
        int i = 0;
        double max = 0;
        while (i != matrix.lignes - 1) {
            max = Utils.maxValue(matrix.tabTetes[i]);
            Cellule c = matrix.tabTetes[i];
            while (c != null) {
                c.value = (c.value / max);
                c = c.next;
            }
            i++;
        }
    }

    public static void ponderationRequete_M(MatriceCreuse matrix) {
        Cellule c = matrix.tabTetes[matrix.lignes - 1];
        double max = Utils.maxValue(matrix.tabTetes[matrix.lignes - 1]);
        while (c != null) {
                c.value = (c.value / max);
                c = c.next;
            }
    }
    
    public static void ponderationDocument_A(MatriceCreuse matrix) {
        int i = 0;
        double max = 0;
        while (i != matrix.lignes - 1) {
            max = Utils.maxValue(matrix.tabTetes[i]);
            Cellule c = matrix.tabTetes[i];
            while (c != null) {
                c.value = 0.5 + 0.5 * (c.value / max);
                c = c.next;
            }
            i++;
        }
    }

    public static void ponderationRequete_A(MatriceCreuse matrix) {
        Cellule c = matrix.tabTetes[matrix.lignes - 1];
        double max = Utils.maxValue(matrix.tabTetes[matrix.lignes - 1]);
        while (c != null) {
                c.value = 0.5 + 0.5 * (c.value / max);
                c = c.next;
            }
    }

    public static void ponderationDocument_l(MatriceCreuse matrix) {
        int i = 0;
        while (i != matrix.lignes - 1) {
            Cellule c = matrix.tabTetes[i];
            while (c != null) {
                c.value = 1 + Math.log(c.value);
                c = c.next;
            }
            i++;
        }
    }

    public static void ponderationRequete_l(MatriceCreuse matrix) {
        Cellule c = matrix.tabTetes[matrix.lignes - 1];
        while (c != null) {
                c.value = 1 + Math.log(c.value);
                c = c.next;
            }
    }

    public static void ponderationDocument_L(MatriceCreuse matrix) {
        int i = 0;
        while (i != matrix.lignes) {
            double s = 0; //somme des nb d'occurences pour chaque document (ligne)
            int t = 0; //nombre de termes (mots) pour chaque document
            double avg = 0; //la moyenne des nb d'occ pour chaque document

            Cellule c = matrix.tabTetes[i]; //cellule courante
            while (c != null) { //parcours de la séquence chainée pour obtenir s et t
                s = s + c.value;
                t++;
                c = c.next;
            }
            avg = s / t;

            c = matrix.tabTetes[i]; //on revient à la tete de la séquence
            while (c != null) { //parcours de la séquence chainée pour changer nb occ 
                c.value = (1 + Math.log(c.value)) / (1 + (Math.log(avg)));
                c = c.next;
            }
            i++;
        }
    }

    public static void ponderationRequete_L(MatriceCreuse matrix) {
            double s = 0; //somme des nb d'occurences pour chaque document (ligne)
            int t = 0; //nombre de termes (mots) pour chaque document
            double avg = 0; //la moyenne des nb d'occ pour chaque document

            Cellule c = matrix.tabTetes[matrix.lignes - 1]; //cellule courante
            while (c != null) { //parcours de la séquence chainée pour obtenir s et t
                s = s + c.value;
                t++;
                c = c.next;
            }
            avg = s / t;

            c = matrix.tabTetes[matrix.lignes - 1]; //on revient à la tete de la séquence
            while (c != null) { //parcours de la séquence chainée pour changer nb occ 
                c.value = (1 + Math.log(c.value)) / (1 + (Math.log(avg)));
                c = c.next;
            }
    }
}