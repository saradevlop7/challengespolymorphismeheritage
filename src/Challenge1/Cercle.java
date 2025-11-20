package Challenge1;

public class Cercle extends Forme {
    private double rayon;

    public Cercle(double rayon){
        this.rayon=rayon;
    }

    public double  calculerAire(){
        return Math.PI*rayon*rayon;
    }

    @Override
    public String toString() {
        return "Cercle{" +
                "rayon=" + rayon +
                '}';
    }
}






