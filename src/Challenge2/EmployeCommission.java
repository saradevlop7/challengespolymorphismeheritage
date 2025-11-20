package Challenge2;

public class EmployeCommission  extends Employer{
    private int ventes;
    private double commission;
    public EmployeCommission(String nom, double SalaireBase, int ventes, double commission) {
        super(nom, SalaireBase);
        this.ventes = ventes;
        this.commission = commission;
    }

    public EmployeCommission(String nom, double SalaireBase) {
        super(nom, SalaireBase);

    }
    @Override
    public double calculerSalaire() {
        return getSalaireBase()+ventes*commission;
    }
}

