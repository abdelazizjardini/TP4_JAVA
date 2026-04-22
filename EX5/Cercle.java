package EX5;

public class Cercle extends Figure {
    private double rayon;

    public Cercle(double x, double y, double rayon) {
        super(x, y);
        this.rayon = rayon;
    }

    @Override
    public void dessiner() {
        System.out.println("Dessin d'un Cercle de rayon " + rayon + " aux coordonnées (" + x + "," + y + ")");
    }

    @Override
    public void redimensionner(double facteur) {
        this.rayon *= facteur;
    }

    @Override
    public double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }

    @Override
    public double calculerSurface() {
        return Math.PI * rayon * rayon;
    }
}