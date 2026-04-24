package inf353;

public class DictionnaireNaif implements Dictionnaire {

    public int NMots; // Nombre max de mots
    public int nombre_mots; // Contient le nombre de mots ajoutés
    public int fin_dico; // LONGUEUR_MAX_MOT * Nombre De Mots
    public char dico[]; // Le tableau qui contient les mots

    public final static int LONGUEUR_MAX_MOT = 40;

    public DictionnaireNaif(int N) {
        this.NMots = N;
        this.nombre_mots = 0;
        this.fin_dico = 0;
        this.dico = new char[N * LONGUEUR_MAX_MOT];
    }

    @Override
    public void vider() {
        fin_dico = 0;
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
                dico[fin_dico + i] = '\0';
                nombre_mots = nombre_mots + 1;
                fin_dico = nombre_mots * LONGUEUR_MAX_MOT;
            }
        }
    }

    @Override
    public int indiceMot(String m) {
        int indice = 0;
        int i = 0;
        while (i != fin_dico) {
            if (dico[i] == m.charAt(0)) {
                int j = 1;
                while (j < m.length() && dico[i + j] == m.charAt(j)) {
                    j = j + 1;
                }
                if (j == m.length() && dico[j + i] == '\0')
                    return indice; // a b c d \0
            }
            i = i + LONGUEUR_MAX_MOT;
            indice = indice + 1;
        }
        return -1;
    }

    @Override
    public String motIndice(int i) {
        int im = i * LONGUEUR_MAX_MOT;
        String mot = "";
        if (im >= fin_dico) {
            System.out.println("out of bound");
            return null;
        } else {
            while (dico[im] != '\0') {
                mot = mot + dico[im];
                im = im + 1;
            }
            return mot;
        }
    }

    @Override
    public boolean contient(String m) {
        int i = 0;
        while (i != fin_dico) {
            if (dico[i] == m.charAt(0)) {
                int j = 1;
                while (j != m.length() && dico[i + j] == m.charAt(j)) {
                    j = j + 1;
                }
                if (j == m.length() && dico[i + j] == '\0')
                    return true;
            }
            i = i + LONGUEUR_MAX_MOT;
        }
        return false;
    }

    @Override
    public int nbMots() {
        return nombre_mots;
    }

    public boolean contientPrefixe(String p) {
        int i = 0;
        int k = 0;
        while (i != fin_dico) {
            k = 0;
            while (k != p.length() && dico[k + i] == p.charAt(k)) {
                k = k + 1;
                if (k == p.length())
                    return true;
            }
            i = i + LONGUEUR_MAX_MOT;
        }
        return false;
    }

    @Override
    public String plusLongPrefixeDe(String mot) {
        int i = 0;
        int n = mot.length();
        String s = "";
        String plusLongPref = "";

        while (i != n) {
            s = s + mot.charAt(i);
            if (contient(s)) {
                plusLongPref = s;
            }
            ;
            i = i + 1;
        }
        return plusLongPref;
    }

    // Methodes en +

    public void afficherDico() {
        int i = 0;
        while (i != fin_dico) {
            int j = 0;
            while (dico[i + j] != '\0') {
                System.out.print(dico[i + j]);
                j++;
            }
            System.out.print(" ");
            i = i + LONGUEUR_MAX_MOT;
        }
        System.out.println();
    }

    @Override
    public void sauver(String path) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'sauver'");
    }
}
