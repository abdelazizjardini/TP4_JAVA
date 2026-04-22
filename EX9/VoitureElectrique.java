package EX9;

public class VoitureElectrique extends Vehicule implements Electrique {
    private int batterie = 100;

    @Override
    public void demarrer() {
        System.out.println("La voiture électrique démarre silencieusement.");
    }

    @Override
    public void charger() {
        this.batterie = 100;
        System.out.println("Batterie chargée à 100%.");
    }

    @Override
    public void verifierBatterie() {
        System.out.println("Niveau de batterie : " + batterie + "%");
    }

    public void afficherAutonomie() {
        System.out.println("Autonomie estimée : " + (batterie * 5) + " km");
    }

    public void optimiserConsommation() {
        System.out.println("Mode éco activé, consommation optimisée.");
    }
}