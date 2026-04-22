package EX4;

public class TestPolymorphisme {
    public static void main(String[] args) {
        Animal[] mesAnimaux = new Animal[2];
        mesAnimaux[0] = new Chien("Rex");
        mesAnimaux[1] = new Chat("Mistigri");

        for (Animal a : mesAnimaux) {
            a.crier();
            a.manger();
            
            if (a instanceof Chien) {
                ((Chien) a).garder();
            } else if (a instanceof Chat) {
                ((Chat) a).ronronner();
            }
            System.out.println("---");
        }
    }
}