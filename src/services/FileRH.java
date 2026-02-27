package services;
import java.util.Queue;
import java.util.LinkedList;

public class FileRH {

    private Queue<String> fileAttente;

    public FileRH(){
        this.fileAttente = new LinkedList<>();
    }

    public void ajouterDemande(String demande){
        fileAttente.offer(demande);
        System.out.println(demande);
        Logger.log(demande);
    }

    public void traiterDemande() throws Exception{
        if(fileAttente.isEmpty()){
            throw new Exception(" Liste vide !");
        }
        System.out.println(fileAttente.poll());
    }

    public int nombreDemandes(){
        return fileAttente.size();
    }

}
