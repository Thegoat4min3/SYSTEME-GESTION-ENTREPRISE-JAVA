package models;
import enums.Departement;
import enums.Grade;

import java.util.ArrayList;
public class Manager extends Employe {

    private ArrayList<Employe> equipe ;

    public Manager(String nom, String prenom, int age, Grade grade, Departement departement) {
        super(nom, prenom, age, grade, departement);
        this.equipe = new ArrayList<>();
    }


    public void ajouterMembreEquipe(Employe e){
        equipe.add(e);
    }

    public void afficherEquipe(){
        for(Employe e : equipe){
            e.sePresenter();
        }
    }

    @Override
    public void sePresenter(){
        super.sePresenter();
        System.out.println(" | Equipes : " + equipe.size() + " Personnes" );
    }


}
