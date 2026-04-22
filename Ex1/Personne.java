package Ex1;

public class Personne {
    String nom, prenom;
    int age;

    public Personne(String n, String p, int a) {
        this.nom = n;
        this.prenom = p;
        this.age = a;

    }

    void afficherinformations() {
        System.out.printf("le nom c'est : %s / le prenom est %s / et l'age est : %d \n ", nom, prenom, age);
    }

    public boolean estMajeur() {
        return age >= 18;
    }

    public void sepresenter() {
        System.out.printf(" Bonjour je m'appelle %s %s je suis agé de %d \n", nom, prenom, age);

    }

}
