package Exe1;

public class Personne {

		String nom;
		String prenom;
		int age;
		public Personne(String nom,String prenom,int age) {
			this.nom=nom;
			this.prenom=prenom;
			this.age=age;
		}
		public void afficherInformations() {
			System.out.println("Nom:"+this.nom);
			System.out.println("Prenom:"+this.prenom);
			System.out.println("Age:"+this.age);
		}
		public boolean estMajeur() {
			return age >= 18;
		}
		public String sePresenter() {
			 return "Je suis " + prenom + " " + nom + " et j'ai " + age + " ans";
			 
		}
	
	       
	}

