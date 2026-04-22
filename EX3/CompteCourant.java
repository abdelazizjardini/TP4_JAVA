package EX3;

public class CompteCourant extends compte {

    private double decouvertMax = 500.0;
    
    private double tauxFrais = 0.05;

    public CompteCourant(double sld) {
        super(sld);
    }
    public void afficher() {
        System.out.println("Compte Courant - Solde actuel : " + solde);
        System.out.println("Découvert autorisé : " + decouvertMax);
    }


    public boolean peutRetirer(double montant) {
        if (solde + decouvertMax >= montant) {
            return true;
        } else {
            return false;
        }
    }

    
    public double calculerfrais() {
        if (solde < 0) {
            
            return Math.abs(solde) * tauxFrais;
        } else {
            return 0.0;
        }
    }
}