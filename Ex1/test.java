package Ex1;

public class test {
    public static void main(String[] args) {
        Personne p = new Personne("jardini", "abdelaziz", 21);
        p.afficherinformations();
        System.out.println(p.estMajeur());
        System.out.println("");
        p.sepresenter();
        System.out.println("========================================================");
        Etudiant e=new Etudiant("Master",19.75,"jardini","abdelaziz",21);
        e.calculerMention();
        System.out.println(e.estAdmis());
        e.afficherProfil();





    }
}
