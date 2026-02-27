import enums.Departement;
import enums.Grade;
import exceptions.EmployeIntrouvableException;
import models.Employe;
import models.Manager;
import models.Stagiaire;
import services.Entreprise;
import services.FileRH;
import services.Logger;


void main() {
    Entreprise e1 = new Entreprise();

    Employe emp1 = new Employe("Fanny" ,"Mamadou Amine" , 20 , Grade.EXPERT , Departement.INFORMATIQUE);
    Employe emp2 = new Employe("Koffi" , "Christ" , 20 , Grade.SENIOR , Departement.COMPTABILITE);
    Employe emp3 = new Employe("Kone" , "Mohamed" , 20 , Grade.SENIOR , Departement.COMPTABILITE);
    Employe emp4 = new Employe("Kouame" , "kouame" , 19 , Grade.SENIOR , Departement.RH);

    Manager m1 = new Manager("Bonni" ,"Jean" , 27, Grade.EXPERT , Departement.RH);
    m1.ajouterMembreEquipe(emp4);
    m1.ajouterMembreEquipe(emp3);

    Stagiaire s1 = new Stagiaire("Georges" , "Georges" , 24 , 6);
    Stagiaire s2 = new Stagiaire("Kader" , "de la fontaine" , 16 , 6);

    System.out.println("------------------------------------------");

    e1.ajouterEmploye(emp1);
    e1.ajouterEmploye(emp2);
    e1.ajouterEmploye(emp3);
    e1.ajouterEmploye(emp4);
    e1.ajouterEmploye(m1);
    e1.ajouterStagiaire(s1);
    e1.ajouterStagiaire(s2);

    System.out.println("------------------------------------------");

    e1.afficherTous();

    System.out.println("------------------------------------------");

    try {
        e1.rechercherEmploye(1);
        e1.rechercherEmploye(10);
    } catch (EmployeIntrouvableException e) {
        System.out.println("Erreur : " + e.getMessage());
    }

    System.out.println("------------------------------------------");

    try{
        e1.rechercherEmploye(10);
    } catch (EmployeIntrouvableException e) {
        System.out.println(e.getMessage());
    }

    System.out.println("------------------------------------------");

    emp2.proumouvoir();
    emp3.proumouvoir();


    FileRH fr = new FileRH();
    fr.ajouterDemande("BONJOUR JE VEUX PASSER UN ENTRETIENT");
    fr.ajouterDemande("DEMANDE DE COLLABORATION");
    fr.ajouterDemande("LETTRE DE DEMISSION");


    System.out.println("------------------------------------------");

    try{
        fr.traiterDemande();
        fr.traiterDemande();
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

    System.out.println("------------------------------------------");


    Logger.afficherLog();



}
