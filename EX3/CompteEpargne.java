package EX3;

public class CompteEpargne extends compte {
    private double tauxInteret = 0.05;

    public CompteEpargne(double sld) {
        super(sld);
    }

    public void ajouterInterets() {
        this.solde += this.solde * tauxInteret;
    }

    @Override
    public void afficher() {
        System.out.println("Compte Épargne - Solde : " + solde);
    }
}