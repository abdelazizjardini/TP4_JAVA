package EX10;

public class Magazine extends Document implements Empruntable {
    private int numero;
    private String datePublication;

    public Magazine(String id, String titre, String auteur, int numero, String date) {
        super(id, titre, auteur);
        this.numero = numero;
        this.datePublication = date;
    }

    @Override
    public int calculerDureeEmpruntMax() {
        return 7;
    }

    @Override
    public boolean estDisponible() {
        return disponible;
    }

    @Override
    public void reserver() {
        System.out.println("Réservation du magazine n°" + numero);
    }

    public void afficherEdition() {
        System.out.println("Édition du : " + datePublication);
    }
}