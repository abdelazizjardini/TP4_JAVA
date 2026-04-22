package EX2;

public class Voiture extends vehicule{
    int nbPortes;
    double carburant;
    public Voiture(String marq,int nb, double carb){
        super(marq);// explicite 
        this.nbPortes=nb;
        this.carburant=carb;
        
    }

    public void afficherdetais(){
        System.out.printf(" la marque est : %s le nombre de portes est %d et le carburant : %f",marque,nbPortes,carburant);

    }
    public void Klaxonner(){
        System.out.println("piiiiiip");


    }
    
}
