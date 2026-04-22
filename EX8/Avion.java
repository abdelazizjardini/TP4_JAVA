package EX8;

public class Avion implements Volant {
    private String modele;
    private int altitude;

    public Avion(String modele) {
        this.modele = modele;
    }

    @Override
    public void voler() {
        System.out.println("L'avion " + modele + " allume ses réacteurs et décolle.");
    }

    @Override
    public void atterrir() {
        System.out.println("L'avion " + modele + " sort son train d'atterrissage.");
    }

    @Override
    public void changerAltitude(int nouvelleAltitude) {
        this.altitude = nouvelleAltitude;
        System.out.println("Le pilote stabilise le " + modele + " à " + altitude + " pieds.");
    }

    public void embarquerPassagers() {
        System.out.println("Embarquement terminé pour le vol " + modele + ".");
    }

    public void afficherAltitude() {
        System.out.println("Altitude actuelle du " + modele + " : " + altitude);
    }
}