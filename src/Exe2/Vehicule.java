package Exe2;

public class Vehicule {
	String marque;
	
	 public Vehicule(String marque) {
	        this.marque = marque;
	    }
	 public void afficherMarque() {
	        System.out.println("Marque du vehicule : " + marque);
	    }

	 public void demarrer() {
	        System.out.println("Le vehicule demarre");
	    }
	 public void arreter() {
	        System.out.println("Le vehicule s'arrête");
	    }
	 
}
