package EX4;

public abstract class Animal {
    protected String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public abstract void crier();

    public void manger() {
        System.out.println(nom + " est en train de manger.");
    }

    public void dormir() {
        System.out.println(nom + " dort paisiblement.");
    }
}