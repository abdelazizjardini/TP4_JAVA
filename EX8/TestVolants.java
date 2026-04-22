package EX8;

public class TestVolants {
    public static void main(String[] args) {
        Volant[] escadrille = new Volant[2];
        escadrille[0] = new Oiseau("Cigogne");
        escadrille[1] = new Avion("Boeing 747");

        for (Volant v : escadrille) {
            v.voler();
            v.changerAltitude(1000);
            
            if (v instanceof Oiseau) {
                ((Oiseau) v).migrer();
            } else if (v instanceof Avion) {
                ((Avion) v).afficherAltitude();
            }
            
            v.atterrir();
            System.out.println("---");
        }
    }
}