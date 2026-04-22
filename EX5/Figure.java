package EX5;

public abstract class Figure {
    protected double x;
    protected double y;

    public Figure(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public abstract void dessiner();
    public abstract void redimensionner(double facteur);
    public abstract double calculerPerimetre();
    public abstract double calculerSurface();

    public void deplacer(double dx, double dy) {
        this.x += dx;
        this.y += dy;
    }
}
