package EX3;

public class test3 {
    public static void main(String[] args) {
        
    
        System.out.println("--- Test Compte Courant ---");
        CompteCourant cc = new CompteCourant(1000);
        cc.deposer(500);
        System.out.print("Après dépôt : ");
        cc.consultersolde();
        
    
        System.out.println("Peut retirer 1800 ? " + cc.peutRetirer(1800));
        cc.retirer(1200); 
        cc.afficher();
        System.out.println("Frais si solde négatif : " + cc.calculerfrais());

        System.out.println("\n--- Test Compte Épargne ---");
        
    
        CompteEpargne ce = new CompteEpargne(2000);
        ce.deposer(1000);
        System.out.print("Avant intérêts : ");
        ce.consultersolde();
        
        ce.ajouterInterets();
        System.out.print("Après intérêts (2%) : ");
        ce.consultersolde();
        
        ce.retirer(500);
        ce.afficher();
    }
}