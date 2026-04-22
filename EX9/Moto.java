package EX9;

public class Moto extends Vehicule {
    private String type;

    public Moto(String type) {
        this.type = type;
    }

    @Override
    public void demarrer() {
        System.out.println("La moto démarre avec un bruit de moteur thermique.");
    }

    public void faireRoueArriere() {
        if (vitesse > 20) {
            System.out.println("La moto fait une roue arrière !");
        } else {
            System.out.println("Vitesse trop faible pour une roue arrière.");
        }
    }

    public void afficherTypeMoto() {
        System.out.println("Type de moto : " + type);
    }
}