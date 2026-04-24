package inf353;

public class Utils {

    public static void swap(double [] array, int i, int j) {
        double temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void swap(String[] array, int i, int j) {
        String temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static int partition(double[] array, String[] follower, int d, int f) {
        double pivot = array[f];
        int i = d - 1;

        for (int j = d; j < f; j++) {
            if (array[j] < pivot) {
                i++;
                swap(array, i, j);
                if (follower != null) {
                    swap(follower, i, j);
                }
            }
        }
        swap(array, i + 1, f);
        if (follower != null) {
            swap(follower, i + 1, f);
        }
        return i + 1;
    }

    public static void TriRapide(double[] array, String[] follower, int d, int f) {
        if (d < f) {
            int par = partition(array, follower, d, f);
            TriRapide(array, follower, d, par - 1);
            TriRapide(array, follower, par + 1, f);
        }
    }

    public static double maxNbOccur(MatriceCreuse matrix, int indice) {
        int i = 0;
        double max = 0;
        while (i != matrix.lignes) {
            max = Math.max(max, matrix.val(i, indice));
            i++;
        }
        return max;
    }

    public static double maxValue(Cellule c) {
        double max = 0;
        while (c != null) {
            max = Math.max(max, c.value);
            c = c.next;
        }
        return max;
    }
    
    public static double valNombre(String s){
        int i = 0;
        double n=0;
        while (i < s.length() && s.charAt(i)!='.') {
            n = n * 10 + (s.charAt(i) - '0');
            i++;
        }
        int j=1;
        while (i + j < s.length()) {
            n = n + (s.charAt(i+j) - '0') * Math.pow(10,(-1)*j);
            j++;
        }
        return n; 
    }


    public static void fusion(double tab[], String array[], int debut, int milieu, int fin) {
        int n1 = milieu - debut + 1;
        int n2 = fin - milieu;
    
        // Créer des tableaux temporaires pour tab et array
        double[] G = new double[n1];
        double[] D = new double[n2];
        String[] GArray = new String[n1];
        String[] DArray = new String[n2];
    
        // Remplir les tableaux temporaires
        for (int i = 0; i < n1; i++) {
            G[i] = tab[debut + i];
            GArray[i] = array[debut + i];
        }
        for (int j = 0; j < n2; j++) {
            D[j] = tab[milieu + 1 + j];
            DArray[j] = array[milieu + 1 + j];
        }
    
        // Fusion des tableaux tout en maintenant l'ordre synchronisé
        int i = 0, j = 0, k = debut;
    
        while (i < n1 && j < n2) {
            if (G[i] >= D[j]) {
                tab[k] = G[i];
                array[k] = GArray[i];
                i++;
            } else {
                tab[k] = D[j];
                array[k] = DArray[j];
                j++;
            }
            k++;
        }
    
        // Copier les éléments restants de G et GArray
        while (i < n1) {
            tab[k] = G[i];
            array[k] = GArray[i];
            i++;
            k++;
        }
    
        // Copier les éléments restants de D et DArray
        while (j < n2) {
            tab[k] = D[j];
            array[k] = DArray[j];
            j++;
            k++;
        }
    }
    
    // Tri par fusion adapté
    public static void triFusion(double tab[], String array[], int debut, int fin) {
        if (debut < fin) {
            // Trouvez le point milieu
            int milieu = (debut + fin) / 2;
    
            // Diviser et trier chaque moitié
            triFusion(tab, array, debut, milieu);
            triFusion(tab, array, milieu + 1, fin);
    
            // Fusionner les moitiés triées
            fusion(tab, array, debut, milieu, fin);
        }
    }
    

}