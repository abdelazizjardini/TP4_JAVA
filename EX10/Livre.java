package EX10;

public class Livre extends Document implements Empruntable {
    private int nombreDePages;
    private String genre;

    public Livre(String id, String titre, String auteur, int pages, String genre) {
        super(id, titre, auteur);
        this.nombreDePages = pages;
        this.genre = genre;
    }

    @Override
    public int calculerDureeEmpruntMax() {
        return 30; 
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    @Override
    public void reserver() {
        System.out.println("Réservation effectuée pour le livre : " + titre);
    }

    public void recommander() {
        System.out.println("Ce livre de genre " + genre + " est fortement recommandé !");
    }
}