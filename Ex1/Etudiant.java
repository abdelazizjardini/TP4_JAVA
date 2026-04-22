package Ex1;

class Etudiant extends Personne {
    String nvEtude;
    double moyenne;

    public Etudiant(String nv, double m, String n, String p, int a) {
        super(n, p, a);
        this.nvEtude = nv;
        this.moyenne = m;

    }

    public void calculerMention() {
        if (moyenne > 10 && moyenne < 12) {
            System.out.println(" passable");

        } else if (moyenne < 14) {
            System.out.println("A.bien");

        } else if (moyenne < 16) {
            System.out.println("Bien");
        } else
            System.out.println("Excellent");

    }

    public boolean estAdmis() {
        return moyenne > 12;
    }

    public void afficherProfil() {
        super.afficherinformations();
        System.out.printf("aussi mon niveau d'etude est :%s avec moyennes : %s \n", nvEtude, moyenne);
    }

}
