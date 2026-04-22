package EX5;

public class Triangle extends Figure {
    private double base;
    private double hauteur;
    private double coteA;
    private double coteB;

    public Triangle(double x, double y, double base, double hauteur, double coteA, double coteB) {
        super(x, y);
        this.base = base;
        this.hauteur = hauteur;
        this.coteA = coteA;
        this.coteB = coteB;
    }

    @Override
    public void dessiner() {
        System.out.println("Dessin Triangle");
    }

    @Override
    public void redimensionner(double facteur) {
        this.base *= facteur;
        this.hauteur *= facteur;
    }

    @Override
    public double calculerPerimetre() {
        return base + coteA + coteB;
    }

    @Override
    public double calculerSurface() {
        return (base * hauteur) / 2;
    }
}