package models;

public class Stagiaire  extends  Personne{

    private int dureeStage;

    public Stagiaire(String nom,String prenom , int age , int dureeStage){
        super(nom,prenom,age);
        this.dureeStage = dureeStage;
    }

    @Override
    public void sePresenter(){
        System.out.println("Stagiaire : " + getPrenom() + " " + getNom() + " | Duree : " + dureeStage + " mois");
    }
}
