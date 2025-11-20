package Challenge2;

public   class Employer {
    private String nom;
    private double salaireBase;

    public Employer(String nom, double SalairBase) {
        this.nom = nom;
        this.salaireBase = salaireBase;
    }

    public  double calculerSalaire(){
        return salaireBase;
    }

    public double getSalaireBase() {
        return salaireBase;
    }

    public void setSalaireBase(double salaireBase) {
        this.salaireBase = salaireBase;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}