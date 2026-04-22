package EX9;

public class TestVehicules {
    public static void main(String[] args) {
        VoitureElectrique tesla = new VoitureElectrique();
        tesla.demarrer();
        tesla.accelerer(50);
        tesla.verifierBatterie();
        tesla.afficherAutonomie();
        tesla.optimiserConsommation();

        System.out.println("---");

        Moto yamaha = new Moto("Sportive");
        yamaha.demarrer();
        yamaha.accelerer(30);
        yamaha.afficherTypeMoto();
        yamaha.faireRoueArriere();
        yamaha.freiner(20);
    }
}