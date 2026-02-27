package services;
import  java.io.*;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.Date;

public class Logger {

    private static final String FICHIER_LOG = "entreprise.log";

    public static void log(String message){
        try(FileWriter fw = new FileWriter(FICHIER_LOG , true) ; BufferedWriter bw = new BufferedWriter(fw)){
            String date = LocalDateTime.now().toString();
            bw.write(date + " " + message);
            bw.newLine();
        }catch (IOException e){
            System.out.println("Erreur : " + e.getMessage());
        }

    }

    public static void afficherLog(){
        try(FileReader fr = new FileReader(FICHIER_LOG ) ; BufferedReader br = new BufferedReader(fr)){
            String line;

            while((line = br.readLine()) != null ){
                System.out.println(line);
            }
        }catch (FileNotFoundException e){
            System.out.println("Fichier introuvable !");
        }catch (IOException e) {
            System.out.println("Erreur lecture : " + e.getMessage());
        }
    }
}
