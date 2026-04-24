package inf353;

public class DictionnaireOcc extends DictionnaireNaif {
    // Dictionnaire avec un tableau qui contient le nombre d'occurence des mots
    public int[] occ;

    public DictionnaireOcc(int N) {
        super(N);
        this.occ = new int[N];
    }

    @Override
    public void ajouterMot(String m) {
        if (nombre_mots < NMots) {
            if (!contient(m)) {
                int i = 0;
                while (i != m.length()) {
                    dico[fin_dico + i] = m.charAt(i);
                    i++;
                }
                occ[nombre_mots] = 1;
                nombre_mots = nombre_mots + 1;
                fin_dico = nombre_mots * LONGUEUR_MAX_MOT;
            } else {
                int i = this.indiceMot(m);
                occ[i] = occ[i] + 1;
            }
        }
    }

    // Methodes en + pour afficher

    public void afficherDicoOcc() {
        afficherDico();
        System.out.println();
        for (int i = 0; i < fin_dico / 40; i++) {
            System.out.print(occ[i] + " ");
        }
        System.out.println();
    }

    public int nbOcc(String mot) {
        return occ[indiceMot(mot)];
    }

}
