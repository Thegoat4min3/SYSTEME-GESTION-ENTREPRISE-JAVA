package enums;

public enum Grade {
    STAGIAIRE(600.0) , JUNIOR(1500.0) , CONFIRME(2500.0) ,
    SENIOR(4000.0) , EXPERT (6000.0) , MANAGER(8000.0);

    private double salaire;

    Grade(double salaire){
        this.salaire = salaire;
    }

    public double getSalaire() {
        return salaire;
    }
}


