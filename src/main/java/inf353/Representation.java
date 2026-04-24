package inf353;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Representation {

    public File repertoire; // Le repertoire qui contient tout les docs a lire
    public File[] files; // Un tableau des docs a lire ! A enlever
    public DictionnaireNaif DicoFichier; //Dictionnaire qui contient le nom des documents

    public String[] strFiles; // Un tableau des docs a lire

    public int nombreDoc; // Nombre de documents dans 'repertoire'

    public Dictionnaire dictionnaire; // Le dico qui contient tout les mots
    public MatriceCreuse matrice; // La matrice de représentation

    int index = 0;

    public Representation(String rep) {
        repertoire = new File(rep);
        nombreDoc = 0;
        determinerTailleCorpus(repertoire);
        this.files = new File[nombreDoc]; // ! A enlever
        this.DicoFichier = new DictionnaireNaif(nombreDoc);
        strFiles = new String[nombreDoc];
        lectureRec(repertoire);
        dictionnaire = new DictionnaireCreux();
        matrice = new MatriceCreuse(nombreDoc);
    }

    public void indexation() {
        lectureRec(repertoire);
        try {
            matrice.sauver("Resultats/Requete");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void determinerTailleCorpus(File file) {
        if (file == null || !file.exists()) { // vérifie que file existe sinon ya tout qui pète
            System.err.println("Problème avec ce dossier : " + file);
            return;
        }
        String[] fichiers = file.list();
        if (fichiers == null) {
            System.err.println("Problème avec ce dossier : " + file);
            return;
        }
        for (String f : fichiers) { // Création d'un objet File a partir de tous les documents
            File filerec = new File(file, f);
            if (filerec.isFile()) { // Si filerec est un fichier, on l'ajoute dans le tableau et le dico
                nombreDoc = nombreDoc + 1;
            } else { // Si c'est un dossier, on fait l'itération récursive dessus
                determinerTailleCorpus(filerec);
            }
        }
    }

    public void lectureRec(File file) { // ! a changer

        if (file == null || !file.exists()) { // vérifie que file existe sinon ya tout qui pète
            System.err.println("Problème avec ce dossier : " + file);
            return;
        }

        String[] fichiers = file.list();
        if (fichiers == null) {
            System.err.println("Problème avec ce dossier : " + file);
            return;
        }

        for (String f : fichiers) { // Création d'un objet File a partir de tous les documents
            File filerec = new File(file, f);

            if (filerec.isFile()) { // Si filerec est un fichier, on l'ajoute dans le tableau et le dico
                this.files[index] = filerec;
                this.DicoFichier.ajouterMot(filerec.getName());
                strFiles[index] = filerec.getName();
                index += 1;
            } else { // Si c'est un dossier, on fait l'itération récursive dessus
                lectureRec(filerec);
            }
        }
    }

    public void creerMatrice() throws IOException {
        int indexLigne = 0;
        for (File file : files) {
            if (indexLigne == nombreDoc) {
                break;
            }
            try {
                LecteurDocumentNaif lecteur = new LecteurDocumentNaif(file);
                lecteur.demarrer();

                while (!lecteur.finDeSequence()) {

                    dictionnaire.ajouterMot(lecteur.elementCourant());
                    int indiceMot = dictionnaire.indiceMot(lecteur.elementCourant());
                    matrice.incremente(indexLigne, indiceMot);
                    lecteur.avancer();

                }
            } catch (Exception e) {
                System.err.println(indexLigne);
                e.printStackTrace();
            }
            indexLigne = indexLigne + 1;

        }
    }

    public void creerMatriceTT() throws IOException {
        dictionnaire = new DictionnaireCreux();
        int indexLigne = 0;
        for (File file : files) {
            if (indexLigne == nombreDoc) {
                break;
            }
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String ligne = br.readLine();

                while (ligne != null) {
                    String[] line = ligne.split("\t");
                    String mdb = line[0];
                    String fct = line[1];
                    String mot = line[2];
                        ligne = br.readLine();

                        if (mdb.endsWith("&gt")||mdb.endsWith("&lt")) {
                            mdb = mdb.substring(0, mdb.length() - 3);
                        }

                        if (mdb.endsWith(".")) {
                            mdb = mdb.substring(0, mdb.length() - 1);
                        }

                        if (mdb.startsWith("'")||mdb.startsWith("\"")) {
                            mdb = mdb.substring(1);
                        }

                        if (mdb.endsWith("'")||mdb.endsWith("\"")) {
                            mdb = mdb.substring(0, mdb.length() - 1);
                        }

                        int index = mot.indexOf('|');

                        if ((fct.equals("ABR")) || (fct.equals("ADJ")) || (fct.equals("ADV")) || (fct.equals("NAM")) || (fct.equals("NOM")) || (fct.equals("NUM")) || (fct.equals("VER:cond")) || (fct.equals("VER:futu")) || (fct.equals("VER:impe")) || (fct.equals("VER:impf")) || (fct.equals("VER:infi")) || (fct.equals("VER:pper")) || (fct.equals("VER:ppre")) || (fct.equals("VER:pres")) || (fct.equals("VER:simp")) || (fct.equals("VER:subi")) || (fct.equals("VER:subp"))) {
                            if (mot.equals("@card@")) {
                                dictionnaire.ajouterMot(mdb);
                                int indiceMot = dictionnaire.indiceMot(mdb);
                                matrice.incremente(indexLigne, indiceMot);
                            } else if (index != -1) {
                                String mot1 = mot.substring(0, index);
                                dictionnaire.ajouterMot(mot1);
                                int indiceMot = dictionnaire.indiceMot(mdb);
                                matrice.incremente(indexLigne, indiceMot);
                            } else if (mdb.equals(mdb.toUpperCase())) {
                                mdb = mdb.toLowerCase();
                                dictionnaire.ajouterMot(mdb);
                                int indiceMot = dictionnaire.indiceMot(mdb);
                                matrice.incremente(indexLigne, indiceMot);
                            } else if (mot.equals("<unknown>")) {
                                dictionnaire.ajouterMot(mdb);
                                int indiceMot = dictionnaire.indiceMot(mdb);
                                matrice.incremente(indexLigne, indiceMot);
                            }else if (mdb.equals("&lt")) {
                                continue;
                            } else {
                                dictionnaire.ajouterMot(mot);
                                int indiceMot = dictionnaire.indiceMot(mot);
                                matrice.incremente(indexLigne, indiceMot);
                            }

                        }
                    }
                }
            catch (IOException | ArrayIndexOutOfBoundsException e) {
                System.err.println(indexLigne);
                e.printStackTrace();
            }
            indexLigne = indexLigne + 1;
        }
    }

}