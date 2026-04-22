package EX4;

public class Chien extends Animal {
    public Chien(String nom) {
        super(nom);
    }

    @Override
    public void crier() {
        System.out.println(nom + " aboie : Ouaf ! Ouaf !");
    }

    public void garder() {
        System.out.println(nom + " surveille la maison.");
    }

    public void jouer() {
        System.out.println(nom + " joue avec une balle.");
    }
}