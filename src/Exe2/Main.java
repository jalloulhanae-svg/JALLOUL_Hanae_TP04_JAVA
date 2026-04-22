package Exe2;

public class Main {
	public static void main(String[] args) {
		
		Voiture voiture = new Voiture("Dacia", 4, "Diesel");
		voiture.afficherMarque();
        voiture.demarrer();
        voiture.afficherDetails(); 
        voiture.klaxonner();
	}
}
