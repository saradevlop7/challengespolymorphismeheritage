package Challenge2;

public class EmployeHoraire extends Employer {
    private int heuresTravaillees;
    private int tauxHoraire;
    public  EmployeHoraire(int heuresTravaillees,int tauxHoraire,String nom,double salaireBase){
        super(nom,salaireBase);
        this.heuresTravaillees=heuresTravaillees;
        this.tauxHoraire=tauxHoraire;
    }

    @Override
    public double calculerSalaire(){
        return  heuresTravaillees* tauxHoraire;
    }
}

