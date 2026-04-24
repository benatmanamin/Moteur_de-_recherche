package inf353;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MatriceCreuse implements MatriceIndex {
    public Cellule[] tabTetes;
    int lignes;

    public MatriceCreuse(int lignes) {
        this.tabTetes = new Cellule[lignes + 1];
        this.lignes = lignes + 1;
    }
    public MatriceCreuse(File file) throws IOException {
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String ligne;
            ligne = reader.readLine();
            if (ligne != null) {
                this.lignes = (int) Utils.valNombre(ligne);
                this.tabTetes = new Cellule[lignes];
                int k = 0;
                while ((ligne = reader.readLine()) != null) {
                    double valeur;
                    int index;
                    int i = 0;
                    String nombre = "";
                    Cellule fictif = new Cellule(0, 0);
                    Cellule c = fictif;
                    while (i < ligne.length()) {
                        nombre = "";
                        while (ligne.charAt(i) != ':') {
                            nombre += ligne.charAt(i);
                            i++;
                        }
                        index = (int) Utils.valNombre(nombre);
                        nombre = "";

                        i++;
                        while (ligne.charAt(i) != ' ') {
                            nombre += ligne.charAt(i);
                            i++;
                        }
                        valeur = Utils.valNombre(nombre);
                        i++;
                        c.next = new Cellule(valeur, index);
                        c = c.next;
                    }
                    tabTetes[k] = fictif.next;
                    k++;
                }
            }
        } catch (Exception e) {
            System.out.println("Error while saving: " + e.getMessage());
        }
    }

    public void sauver(String path) throws FileNotFoundException {
        try (FileWriter fileWriter = new FileWriter(path);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
            bufferedWriter.write("");
            bufferedWriter.append(lignes + "");
            bufferedWriter.newLine();

            for (Cellule courant : tabTetes) {
                while (courant != null) {
                    bufferedWriter.append(courant.index + ":" + courant.value + " ");
                    courant = courant.next;
                }
                bufferedWriter.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error while saving: " + e.getMessage());
        }
        System.out.println("Matrice créée dans " + path);
    }

    public void sauverDouble(String path) throws FileNotFoundException {
        try (FileWriter fileWriter = new FileWriter(path);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
            bufferedWriter.write("");
            bufferedWriter.append(lignes + "");
            bufferedWriter.newLine();

            for (Cellule courant : tabTetes) {
                while (courant != null) {
                    String d4 = String.format("%.4f", courant.value);
                    bufferedWriter.append(courant.index + ":" + d4 + " ");
                    courant = courant.next;
                }
                bufferedWriter.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error while saving: " + e.getMessage());
        }
        System.out.println("Matrice créée dans " + path);
    }


    @Override
    public double val(int ndoc, int nterm) {
        Cellule tete = tabTetes[ndoc];
        while (tete != null) {
            if (tete.index == nterm) {
                return tete.value;
            }
            if (tete.index > nterm) {
                break;
            }
            tete = tete.next;
        }
        return 0;
    }

    @Override
    public void incremente(int ndoc, int nterm) {
        Cellule tete = tabTetes[ndoc];
        if (tete == null) {
            tabTetes[ndoc] = new Cellule(1, nterm);
            return;
        }

        Cellule precedent = null;
        while (tete != null && tete.index < nterm) {
            precedent = tete;
            tete = tete.next;
        }

        if (tete != null && tete.index == nterm) {
            tete.value += 1;
        } else {
            Cellule nouvelleCellule = new Cellule(1, nterm, tete);
            if (precedent == null) {
                tabTetes[ndoc] = nouvelleCellule;
            } else {
                precedent.next = nouvelleCellule;
            }
        }
    }

    @Override
    public void affecte(int ndoc, int nterm, double val) {
        Cellule tete = tabTetes[ndoc];
        if (tete == null) {
            tabTetes[ndoc] = new Cellule(val, nterm);
            return;
        }
        Cellule precedent = null;
        while (tete != null && tete.index < nterm) {
            precedent = tete;
            tete = tete.next;
        }
        if (tete != null && tete.index == nterm) {
            tete.value = val;
        } else {
            Cellule nouvelleCellule = new Cellule(val, nterm, tete);
            if (precedent == null) {
                tabTetes[ndoc] = nouvelleCellule;
            } else {
                precedent.next = nouvelleCellule;
            }
        }
    }

    //Change le nombre d'occurence d'un terme dans un document SI LE TERME EXISTE
    public void change(int ndoc, int nterm, double val) {
        Cellule tete = tabTetes[ndoc];
        while (tete != null && tete.index < nterm) {
            tete = tete.next;
        }
        if (tete != null && tete.index == nterm) {
            tete.value = val;
        }
    }
}
