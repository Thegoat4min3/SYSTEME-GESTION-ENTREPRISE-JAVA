package services;

import enums.Departement;
import exceptions.EmployeIntrouvableException;
import models.Employe;
import models.Stagiaire;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;

public class Entreprise {

    private static String nomEntreprise;
    private ArrayList<Employe> employes;
    private HashSet<Stagiaire> stagiaires;
    private TreeSet<String> nomsUniques;

    public Entreprise(){
        this.employes = new ArrayList<>();
        this.stagiaires = new HashSet<>();
        this.nomsUniques =new TreeSet<>();
    }

    public void ajouterEmploye(Employe e){
        employes.add(e);
        nomsUniques.add(e.getNom() + " " + e.getPrenom());
        Logger.log("Employé ajouté : " + e.getNom() + " " + e.getPrenom());
    }

    public void ajouterStagiaire(Stagiaire s) {
        stagiaires.add(s);
        Logger.log("Stagiaire ajouté : " + s.getNom());
    }

    public void rechercherEmploye(int id) throws EmployeIntrouvableException {
        for (Employe e : employes) {
            if (e.getId() == id) {
                e.sePresenter();
                return;
            }
        }
        throw new EmployeIntrouvableException("Employé avec id " + id + " introuvable !");
    }

    public void afficherTous(){
        for(Employe employe : employes){
            employe.sePresenter();
        }
    }

    public void afficherParDepartement(Departement d) {
        for (Employe e : employes) {
            if (e.getDepartement() == d) {
                e.sePresenter();
            }
        }
    }



}
