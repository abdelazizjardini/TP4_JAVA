package EX5;

public class TestGraphique {
    public static void main(String[] args) {
        Figure[] figures = new Figure[2];
        figures[0] = new Cercle(10, 10, 5);
        figures[1] = new Triangle(0, 0, 4, 3, 5, 5);

        for (Figure f : figures) {
            f.dessiner();
            System.out.println("Surface : " + f.calculerSurface());
            System.out.println("Périmètre : " + f.calculerPerimetre());
            f.deplacer(5, 5);
            f.redimensionner(2);
            System.out.println("Après redimensionnement (x2), Surface : " + f.calculerSurface());
            System.out.println("---");
        }
    }
}