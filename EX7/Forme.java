package EX7;

public abstract class Forme {
    
    public abstract double calculerSurface();
    public abstract double calculerPerimetre();
    public abstract boolean validerDimensions();

    public void afficherDescription() {
        System.out.println("Ceci est une forme géométrique de surface : " + calculerSurface());
    }

    public void comparerSurface(Forme f) {
        if (this.calculerSurface() > f.calculerSurface()) {
            System.out.println("La forme actuelle est plus grande.");
        } else if (this.calculerSurface() < f.calculerSurface()) {
            System.out.println("La forme fournie est plus grande.");
        } else {
            System.out.println("Les deux formes ont la même surface.");
        }
    }
}