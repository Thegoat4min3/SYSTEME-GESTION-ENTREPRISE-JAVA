package models;

import enums.Departement;
import enums.Grade;

public class Employe extends  Personne{

    private int id;
    private Grade grade;
    private Departement departement;
    private  static int compteur = 0;

    public Employe(String nom , String prenom , int age , Grade grade , Departement departement){
        super(nom, prenom, age);
        this.id = compteur++;
        this.grade = grade;
        this.departement = departement;

    }

    public Departement getDepartement() {
        return departement;
    }

    public int getId() {
        return id;
    }

    public Grade getGrade() {
        return grade;
    }


    @Override
    public void sePresenter(){
        System.out.println(id + " | " + getPrenom() + " | " + getNom() + " | " + departement + " | " + grade + " | " + grade.getSalaire());
    }

    public void proumouvoir(){
        Grade[] grades = grade.values();
        int prochainIndex = grade.ordinal() + 1;
        if(prochainIndex < grades.length){
            grade = grades[prochainIndex];
        }
    }
}
