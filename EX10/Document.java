package EX10;

public abstract class Document {
    protected String identifiant;
    protected String titre;
    protected String auteur;
    protected boolean disponible;

    public Document(String id, String titre, String auteur) {
        this.identifiant = id;
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true;
    }

    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println("Document emprunté avec succès.");
        } else {
            System.out.println("Ce document n'est pas disponible.");
        }
    }

    public void retourner() {
        disponible = true;
        System.out.println("Document retourné.");
    }

    public void afficherInformations() {
        System.out.println("[" + identifiant + "] " + titre + " - " + auteur + " (Dispo: " + disponible + ")");
    }

    public abstract int calculerDureeEmpruntMax();
}