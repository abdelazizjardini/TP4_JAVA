package EX10;

public class test10 {
    public static void main(String[] args) {
        
        System.out.println("--- Création des documents ---");
        
        Livre monLivre = new Livre("L01", "Les Misérables", "Victor Hugo", 1500, "Roman");
        Magazine monMagazine = new Magazine("M01", "Science & Vie", "Collectif", 1234, "Avril 2024");
        DocumentNumerique monDocNum = new DocumentNumerique("D01", "Cours Java", "Pr. Cherradi", "PDF", 2.5);

        System.out.println("\n--- Test du Livre ---");
        monLivre.afficherInformations();
        System.out.println("Durée emprunt max : " + monLivre.calculerDureeEmpruntMax() + " jours");
        monLivre.reserver();
        monLivre.emprunter();
        monLivre.recommander();

        System.out.println("\n--- Test du Magazine ---");
        monMagazine.afficherInformations();
        System.out.println("Durée emprunt max : " + monMagazine.calculerDureeEmpruntMax() + " jours");
        monMagazine.afficherEdition();
        monMagazine.emprunter();

        System.out.println("\n--- Test du Document Numérique ---");
        monDocNum.afficherInformations();
        monDocNum.consulter();
        monDocNum.afficherResume();
        monDocNum.telecharger();

        System.out.println("\n--- Test du Polymorphisme ---");
        Document[] biblio = {monLivre, monMagazine, monDocNum};
        
        for (Document d : biblio) {
            System.out.println("Titre: " + d.titre + " | Durée max: " + d.calculerDureeEmpruntMax());
        }
    }
}