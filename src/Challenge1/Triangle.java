package Challenge1;

public class Triangle extends Forme {
    private double labase;
    private double hauteur;
    public Triangle(double labase, double hauteur){
        this.labase=labase;
        this.hauteur=hauteur;
    }
    public double  calculerAire(){
        return labase*hauteur/2;
    }

    @Override
    public String toString() {
        return "Triangle{" +
                "labase=" + labase +
                ", hauteur=" + hauteur +
                '}';
    }
}

