package Exe1;

public class Etudiant extends Personne{
	String niveauDetude;
	 double moyenne ;
	 
	 public Etudiant(String nom , String prenom , int age ,String niveauDetude,double moyenne) {
		 super(nom,prenom,age);
		 this.niveauDetude=niveauDetude;
		 this.moyenne=moyenne;
		 
	 }
	 public String calculerMention() {
	        if (moyenne >= 16) return "Très Bien";
	        if (moyenne >= 14) return "Bien";
	        if (moyenne >= 12) return "Assez Bien";
	        if (moyenne >= 10) return "Passable";
	        return "Insuffisant";
	    }
	 public boolean estAdmis() {
	        return moyenne >= 10;
	    }
	 public void afficherProfil() {
		 System.out.println(" Profil Academique ");
	        System.out.println("Etudiant : " + prenom + " " + nom);
	        System.out.println("Niveau : " + niveauDetude);
	        System.out.println("Moyenne : " + moyenne + "/20");
	        System.out.println("Mention : " + calculerMention());
	        System.out.println("Resultat : " + (estAdmis() ? "Valide" : "Non Valide"));

	 }
}
