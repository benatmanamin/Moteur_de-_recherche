package inf353;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class LecteurDocumentNaif implements AccesSequentielModele1<String> {

    public FileReader filereader; // un lecteur de de fichier.
    public String mot; // le dernier mot lu.
    public int c; // le code ascii du dernier caractère lu.
    public static DictionnaireCreux dicoStoplist;


    public LecteurDocumentNaif(File file) {
        try {
            filereader = new FileReader(file);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        mot = "";
    }

    @Override
    public void demarrer() {
        try {
            c = filereader.read();
            while (c != -1 && !estAlphanum(c)) {
                c = filereader.read();
            }
            while (c != -1 && estAlphanum(c)) {
                mot = mot + (char) c;
                c = filereader.read();
            }
            while (c != -1 && !estAlphanum(c)) {
                c = filereader.read();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
    }

    @Override
    public void avancer() {
        mot = "";
        try {
            while (c != -1 && estAlphanum(c)) {
                mot = mot + (char) c;
                c = filereader.read();
            }
            while (c != -1 && !estAlphanum(c)) {
                c = filereader.read();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public boolean finDeSequence() {
        return c == -1 && mot == "";
    }

    @Override
    public String elementCourant() {
        while(dicoStoplist.contient(mot.toLowerCase()) && !finDeSequence()) avancer();
        return mot.toLowerCase(); // Renvoie le mot en full min (pour éviter d'avoir des mots dupliqués)
    }

    // Retourne vrai ssi le caractère ce code ascii c est alphanumérique.
    public boolean estAlphanum(int c) {
        return (c >= '0' && c <= '9')
                || (c >= 'a' && c <= 'z')
                || (c >= 'A' && c <= 'Z')
                || (c == 'é' || c == 'è' || c == 'ç')
                || (c >= 'a' && c <= 'z')
                || (c >= 'A' && c <= 'Z')
                || (c == 'é' || c == 'è' || c == 'ç' || c == 'à' || c == 'ù' || c == 'ê' || c == 'î' || c == 'â'
                || c == 'ô' || c == 'û' || c == 'ï' || c == 'ë');
    }

    public static void creerStopList(){
        dicoStoplist = new DictionnaireCreux();
        try(FileReader fr = new FileReader("Resultats/StopWords");
        BufferedReader br = new BufferedReader(fr);){
            String stop = br.readLine();
            while (stop != null) {
                stop = stop.trim();
                if (!stop.isEmpty()) {
                    dicoStoplist.ajouterMot(stop);
                }
                stop = br.readLine();
            }            
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    } 
    
}
