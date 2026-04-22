package Exe2;

public class Voiture extends Vehicule {
    int nbrPortes; 
    String carburant; 

    
    public Voiture(String marque, int nbPortes, String carburant) {
        super(marque); 
        this.nbrPortes = nbPortes;
        this.carburant = carburant;
    }

    public void afficherDetails() { 
        afficherMarque();
        System.out.println("Portes : " + nbrPortes + " Carburant : " + carburant);
    }

    public void klaxonner() { 
        System.out.println("la voiture klaxone");
    }
}