package Exe3;

public class Main {
	public static void main(String[] args) {
		CompteCourant cc = new CompteCourant(1000, false);
		cc.deposer(200);
        cc.calculerFrais();
        cc.afficher(); 
        
        CompteEpargne ce = new CompteEpargne(5000, 0.05);
        ce.ajouterInterets();
        ce.afficher();
	}

}
