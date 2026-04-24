package inf353;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class ExtensionRequete {
    public String rlt;

    public static String ExtensionRequeteSyno(String req, String path) throws FileNotFoundException { //la requete est sous la forme de string pour qu'on puisse voir si l'expression "mot1_mot2_mot3_..." est présente 

        File syns = new File(path);
        String expr1 = "";
        String expr2 = "";
        String aAjouter = "";

        try(BufferedReader bfr = new BufferedReader(new FileReader(syns))) {
            String ligne = bfr.readLine();
            if (ligne != null) {
                while(ligne != null) {
                    String[] expr = ligne.split("\\s+"); 
                    if(expr.length == 2) { //ligne: expr1 expr2
                        expr1 = expr[0];
                        expr2 = expr[1];
                    }
                    else {
                        System.err.println("Erreur : ligne mal formatée" + ligne);
                        continue; 
                    }

                    expr1 = expr1.replace("", " "); //expr1 devient "mot1 mot2 mot3 ..." au lieu de "mot1_mot2_mot3..."
                    expr2 = expr2.replace("", " "); //expr2 devient "mot1 mot2 mot3 ..." au lieu de "mot1_mot2_mot3..."

                    if(req.contains(expr1)) {
                        if(!req.contains(expr2)){ //ajout de expr2 à aAjouter
                            aAjouter = aAjouter + " " + expr2;
                        }
                    }

                    ligne = bfr.readLine();
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            e.printStackTrace();
        }
        return (req + " " + aAjouter);
    }

    public static String ExtensionRequeteLexi(String req, String path, String[] rlts) { //utiliser le fichier de relations lexicales 
        //le tableau contient le type de relation à choisir "synonym", "approximateSynonym", "antonym", "hypernym", "holonym", "hyponym" ou "meronym" 

        File file = new File(path);
        String expr1 = "";
        String expr2 = ""; //relation
        String expr3 = "";
        String aAjouter = "";

        try(BufferedReader bfr = new BufferedReader(new FileReader(file))) {
            String ligne = bfr.readLine();
            if (ligne != null) {
                while(ligne != null) {
                    String[] expr = ligne.split("\\s+"); //cette fois on a un triplet par ligne 
                    if(expr.length==3) {
                        expr1 = expr[0];
                        expr2 = expr[1]; 
                        expr3 = expr[2];
                    }
                    else {
                        System.err.println("Erreur : ligne mal formatée" + ligne);
                        continue;
                    }
                    expr1 = expr1.replace("_", " ");
                    expr3 = expr3.replace("_", " ");

                    boolean bool1 = false; 
                    int i = 0;
                    while(i!=rlts.length && !rlts[i].equals(expr2)) { //pour prendre uniquement les relations précisées
                        i++;
                    } 
                    if(i!=rlts.length) {
                        bool1 = true;
                    }

                    String[] rq = req.split("\\s+");
                    
                    boolean bool2 = false; 
                    int j = 0;
                    while(j!=rq.length && !rq[j].equals(expr1)) { 
                        j++;
                    } 
                    if(j!=rq.length) {
                        bool2 = true;
                    }

                    if(bool1 && bool2) {
                        if(!req.contains(expr3)){ //ajout de expr3 à aAjouter
                            aAjouter = aAjouter + " " + expr3;
                        }
                    }

                    ligne = bfr.readLine(); 
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la lecture du fichier : " + e.getMessage());
            e.printStackTrace();
        }
        return (req + " " + aAjouter);
    }  
 
}