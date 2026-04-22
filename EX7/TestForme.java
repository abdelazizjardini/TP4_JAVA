package EX7;

public class TestForme {
    public static void main(String[] args) {
        Forme rect = new Rectangle(5, 10);
        Forme circ = new Cercle(3);

        if (rect.validerDimensions()) {
            rect.afficherDescription();
            System.out.println("Périmètre Rectangle : " + rect.calculerPerimetre());
        }

        if (circ.validerDimensions()) {
            circ.afficherDescription();
            System.out.println("Périmètre Cercle : " + circ.calculerPerimetre());
        }

        System.out.println("\n--- Comparaison ---");
        rect.comparerSurface(circ);
    }
}