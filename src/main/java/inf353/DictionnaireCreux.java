package inf353;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class DictionnaireCreux implements Dictionnaire {
    CelluleString[] dico;
    int nbMots;

    public final static int NbMax=250000;

    public DictionnaireCreux() {
        this.dico = new CelluleString[NbMax];
        this.nbMots = 0;
    }

    public DictionnaireCreux(String path) throws IOException {
        this.nbMots = 0;
        File file = new File(path);
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String ligne;
                this.dico = new CelluleString[NbMax];
                int k = 0;
                while (k != NbMax) {
                    ligne = reader.readLine();
                    if (ligne!=null) {
                        String valeur;
                        int index;
                        int i = 0;
                        String mot = "";
                        CelluleString fictif = new CelluleString(null, 0);
                        CelluleString c = fictif;
                        while (i < ligne.length()) {
                            mot = "";
                            while (i < ligne.length() && ligne.charAt(i) != ':') {
                                mot += ligne.charAt(i);
                                i++;
                            }
                            index = (int) Utils.valNombre(mot);
                            mot = "";

                            i++;
                            while (i < ligne.length() && ligne.charAt(i) != ' ') {
                                mot += ligne.charAt(i);
                                i++;
                            }
                            valeur = mot;
                            i++;
                            c.next = new CelluleString(valeur, index);
                            this.nbMots++;
                            c = c.next;
                        }
                        dico[k] = fictif.next;
                    }

                    k++;
                }

        } catch (Exception e){
            System.out.println("Error while reading: " + e.getMessage());
        }
    }
    

    @Override
    public void vider() {
        this.nbMots = 0;
        this.dico = new CelluleString[NbMax];
    }

    @Override
    public void ajouterMot(String m) {
        if (!this.contient(m)) {
            int i = Math.abs(m.hashCode() % NbMax);
            CelluleString c = dico[i]; 
            if (c==null) {
                dico[i]=new CelluleString(m, nbMots);
            }
            else{
                while (c.next != null) {
                    c = c.next;
                }
                c.next=new CelluleString(m, nbMots);
            }
            
            this.nbMots++; 
        }
    }

    @Override
    public int indiceMot(String m) {
        if (this.contient(m)) {
            int i = Math.abs(m.hashCode() % NbMax);
            CelluleString c = dico[i];
            while (!c.value.equals(m)) {
                c = c.next;
            }
            return c.index;
        }
        return -1;
    }

    @Override
    public String motIndice(int i) {
        return null;
    }

    @Override
    public boolean contient(String m) {
        int i = Math.abs(m.hashCode() % NbMax);
        CelluleString c = dico[i];
        while (c != null && !c.value.equals(m)){
            c=c.next;
        }
        return c != null;

    }

    @Override
    public int nbMots() {
        return nbMots;
    }

    @Override
    public boolean contientPrefixe(String p) {
        return false;
    }

    @Override
    public String plusLongPrefixeDe(String mot) {
        return null;
    }

    public void sauver(String path){
        try (FileWriter fileWriter = new FileWriter(path);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter)) {
            bufferedWriter.write("");
            for (CelluleString courant : dico) {
                while (courant != null) {
                    bufferedWriter.append(courant.index + ":" + courant.value + " ");
                    courant = courant.next;
                }
                bufferedWriter.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error while saving: " + e.getMessage());
        }
        System.out.println("Dictionnaire créée dans " + path);
    }



}