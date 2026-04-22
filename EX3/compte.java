package EX3;
public abstract class compte {
    protected double solde;

    public compte(double sld) {
        this.solde = sld;
    }

    public void deposer(double montant) {
        this.solde += montant;
    }

    public void retirer(double montant) {
        if (solde >= montant) {
            this.solde -= montant;
        } else {
            System.out.println("votre solde est insuffisant !!");
        }
    }

    public void consultersolde() {
        System.out.println("votre solde est : " + solde);
    }

    public abstract void afficher(); 
}