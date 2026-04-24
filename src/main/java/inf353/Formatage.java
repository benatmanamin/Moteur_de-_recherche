package inf353;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Formatage {

    public static void format(Representation rep, String savePath, String rqPath) {
        String iter = "Q0"; //Constante ignorée selon le prof
        String run_id = "STANDARD";
        String resultsFile = savePath;
        File rqFolder = new File(rqPath);

        if (rqFolder.isDirectory()) {
            try (FileWriter fileWriter = new FileWriter(resultsFile); BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {

                File[] files = rqFolder.listFiles();

                if (files != null) {
                    Arrays.sort(files, (f1, f2) -> f1.getName().compareTo(f2.getName())); // ! remplacer par la fonction de tri de laura
                }

                Okapi okapi = new Okapi(rep);
                // PonderationLocale.ponderationDocument_l(representation.matrice);
                PonderationGlobale PondG = new PonderationGlobale(rep.matrice, rep.dictionnaire.nbMots(), rep.nombreDoc); //ponderation globale
                PondG.PonderationGlobaleP();
                PondG.PonderationGlobaleT();

                for (File f : files) {

                    String[] docs = new String[rep.strFiles.length];
                    int n = 0;
                    while (n != rep.strFiles.length && rep.strFiles[n] != null) {
                        docs[n] = rep.strFiles[n];
                        n++;
                    }
                    String query_id = "";

                    if (f.getName().charAt(0) != 'C') {
                        continue;
                    }
                    for (int i = 1; i < f.getName().length(); i++) {
                        if (i == 1 && f.getName().charAt(i) == '0') {
                            continue;
                        }
                        query_id += f.getName().charAt(i);
                    }
                    LecteurDocumentNaif lecteur = new LecteurDocumentNaif(f);
                    String requeteCourante = "";
                    while (!lecteur.finDeSequence()) {
                        requeteCourante += lecteur.elementCourant() + " ";
                        lecteur.avancer();
                    }

                    // String rlts[] = {"synonym", "approximateSynonym", "holonym"};
                    // String newRequete = ExtensionRequete.ExtensionRequeteLexi(requeteCourante, "relationsLexicales", rlts); 
                    Requete requete = new Requete(rep.matrice, rep.dictionnaire, requeteCourante);

                    
                    // ntcnnn valeur = new ntcnnn(rep.matrice, PondG.p, PondG.p); //ltnntc
                    ProduitPondG valeur = new ProduitPondG(rep.matrice, PondG.p);
                    // ProduitScalaire valeur = new ProduitScalaire(rep.matrice);
                    // NormalisationCosinus valeur = new NormalisationCosinus(rep.matrice);

                    PonderationLocale.ponderationRequete_l(rep.matrice);

                    Utils.triFusion(valeur.scores, docs, 0, valeur.scores.length - 1);
                    int i = 0;
                    while (i != 2500) {
                        String toApp = query_id + "\t" + iter + "\t" + docs[i] + "\t" + Integer.toString(i + 1) + "\t" + valeur.scores[i] + "\t" + run_id;
                        bufferedWriter.append(toApp);
                        bufferedWriter.newLine();
                        i++;
                    }
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println(e);
            }

        } else {
            System.out.println("Args4 ne contient aucun fichier");
        }

    }

    public static void formatTT(Representation rep, String savePath, String rqPath) throws IOException {
        String iter = "Q0"; //Constante ignorée selon le prof
        String run_id = "STANDARD";
        String resultsFile = savePath;
        File rqFolder = new File(rqPath);

        if (rqFolder.isDirectory()) {
            try (FileWriter fileWriter = new FileWriter(resultsFile); BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {

                File[] files = rqFolder.listFiles();

                if (files != null) {
                    Arrays.sort(files, (f1, f2) -> f1.getName().compareTo(f2.getName()));
                }

                // PonderationGlobale PondG = new PonderationGlobale(rep.matrice, rep.dictionnaire.nbMots(),rep.nombreDoc); //ponderation globale
                // PondG.PonderationGlobaleP();
                // PondG.PonderationGlobaleT();

                for (File f : files) {

                    String[] docs = new String[rep.strFiles.length];
                    int n = 0;
                    while (n != rep.strFiles.length && rep.strFiles[n] != null) {
                        docs[n] = rep.strFiles[n];
                        n = n + 1;
                    }

                    System.out.println(f.getName());
                    String query_id = "";

                    if (f.getName().charAt(0) != 'C') {
                        continue;
                    }

                    for (int i = 1; i < f.getName().length(); i++) {
                        if (i == 1 && f.getName().charAt(i) == '0') {
                            continue;
                        }
                        query_id = query_id + f.getName().charAt(i);
                    }

                    String requeteCourante = "";
                    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                        String ligne = br.readLine();

                        while (ligne != null) {
                            String[] line = ligne.split("\t");
                            String mdb = line[0];
                            String fct = line[1];
                            String mot = line[2];
                            ligne = br.readLine();

                            if (mdb.endsWith("&gt") || mdb.endsWith("&lt")) {
                                mdb = mdb.substring(0, mdb.length() - 3);
                            }

                            if (mdb.endsWith(".")) {
                                mdb = mdb.substring(0, mdb.length() - 1);
                            }

                            if (mdb.startsWith("'") || mdb.startsWith("\"")) {
                                mdb = mdb.substring(1);
                            }

                            if (mdb.endsWith("'") || mdb.endsWith("\"")) {
                                mdb = mdb.substring(0, mdb.length() - 1);
                            }

                            int index = mot.indexOf('|');

                            if ((fct.equals("ABR")) || (fct.equals("ADJ")) || (fct.equals("ADV")) || (fct.equals("NAM")) || (fct.equals("NOM")) || (fct.equals("NUM")) || (fct.equals("VER:cond")) || (fct.equals("VER:futu")) || (fct.equals("VER:impe")) || (fct.equals("VER:impf")) || (fct.equals("VER:infi")) || (fct.equals("VER:pper")) || (fct.equals("VER:ppre")) || (fct.equals("VER:pres")) || (fct.equals("VER:simp")) || (fct.equals("VER:subi")) || (fct.equals("VER:subp"))) {
                                if (mot.equals("trouver") || mot.equals("document") || mot.equals("aborder")) {
                                    continue;
                                }
                                if (mot.equals("@card@")) {
                                    requeteCourante = requeteCourante + mdb + " ";
                                } else if (index != -1) {
                                    String mot1 = mot.substring(0, index);
                                    requeteCourante = requeteCourante + mot1 + " ";
                                } else if (mdb.equals(mdb.toUpperCase())) {
                                    mdb = mdb.toLowerCase();
                                    requeteCourante = requeteCourante + mdb + " ";
                                } else if (mot.equals("<unknown>")) {
                                    requeteCourante = requeteCourante + mdb + " ";
                                } else if (mdb.equals("&lt")) {
                                    continue;
                                } else {
                                    requeteCourante = requeteCourante + mot + " ";
                                }
                            }
                        }
                    }


                    Requete requete = new Requete(rep.matrice, rep.dictionnaire, requeteCourante);

                    // ProduitPondG valeur = new ProduitPondG(rep.matrice, PondG.p);
                    NormalisationCosinus valeur = new NormalisationCosinus(rep.matrice);

                    Utils.triFusion(valeur.scores, docs, 0, valeur.scores.length - 1);
                    int i = 0;
                    while (i != 500) {
                        String toApp = query_id + "\t" + iter + "\t" + docs[i] + "\t" + Integer.toString(i + 1) + "\t" + valeur.scores[i] + "\t" + run_id;
                        bufferedWriter.append(toApp);
                        bufferedWriter.newLine();
                        i++;
                    }

                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println(e);
            }
        } else {
            System.out.println("Args4 ne contient aucun fichier");
        }
    }
}
