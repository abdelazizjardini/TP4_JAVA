package EX2;

public  class vehicule {
    String marque;
    public vehicule(String mrq){
        this.marque=mrq;
    }

    
public void afficherMarque(){
    System.out.printf("la marque est %s",marque);
}
public void  demarrer(){
    System.out.println("la voiture est demare");

}
public void arreter(){
    System.out.println("la voiture est arrete");

}



}
