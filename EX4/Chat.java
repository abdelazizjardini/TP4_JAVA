package EX4;

public class Chat extends Animal {
    public Chat(String nom) {
        super(nom);
    }

    @Override
    public void crier() {
        System.out.println(nom + " miaule : Miaou !");
    }

    public void ronronner() {
        System.out.println(nom + " fait : Ronron...");
    }

    public void grimper() {
        System.out.println(nom + " grimpe sur l'arbre.");
    }
}