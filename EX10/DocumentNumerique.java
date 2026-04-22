
package EX10;

public class DocumentNumerique extends Document implements Consultable {
    private String format;
    private double tailleFichier;

    public DocumentNumerique(String id, String titre, String auteur, String format, double taille) {
        super(id, titre, auteur);
        this.format = format;
        this.tailleFichier = taille;
    }

    @Override
    public int calculerDureeEmpruntMax() {
        return 0; 
    }

    @Override
    public void consulter() {
        System.out.println("Ouverture du document " + format + " en cours...");
    }

    @Override
    public void afficherResume() {
        System.out.println("Résumé numérique du titre : " + titre);
    }

    public void telecharger() {
        System.out.println("Téléchargement de " + tailleFichier + " MB terminé.");
    }
}