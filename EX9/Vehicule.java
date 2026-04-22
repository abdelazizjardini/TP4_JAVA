package EX9;

public abstract class Vehicule {
    protected int vitesse;

    public Vehicule() {
        this.vitesse = 0;
    }

    public void accelerer(int valeur) {
        this.vitesse += valeur;
        System.out.println("Vitesse actuelle : " + vitesse + " km/h");
    }

    public void freiner(int valeur) {
        this.vitesse = Math.max(0, this.vitesse - valeur);
        System.out.println("Vitesse après freinage : " + vitesse + " km/h");
    }

    public abstract void demarrer();
}