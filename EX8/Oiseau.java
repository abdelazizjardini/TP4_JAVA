package EX8;

public class Oiseau implements Volant {
    private String espece;
    private int altitude;

    public Oiseau(String espece) {
        this.espece = espece;
    }

    @Override
    public void voler() {
        System.out.println(espece + " bat des ailes pour s'envoler.");
    }

    @Override
    public void atterrir() {
        System.out.println(espece + " se pose sur une branche.");
    }

    @Override
    public void changerAltitude(int nouvelleAltitude) {
        this.altitude = nouvelleAltitude;
        System.out.println(espece + " plane désormais à " + altitude + " mètres.");
    }

    public void migrer() {
        System.out.println(espece + " part vers les pays chauds.");
    }

    public void construireNid() {
        System.out.println(espece + " prépare son nid.");
    }
}