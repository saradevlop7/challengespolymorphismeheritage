package Challenge1;

public class Rectangle extends Forme {
    private double largeur;
    private double hauteur;

    public Rectangle(double largeur, double hauteur){
        this.largeur=largeur;
        this.hauteur=hauteur;
    }
    public double  calculerAire(){
        return Math.PI*largeur*hauteur;
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "largeur=" + largeur +
                ", hauteur=" + hauteur +
                '}';
    }
}


