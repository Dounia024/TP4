package EX1;

public class MainEx1 {
	  public static void main(String[] args) {
	        Etudiant e = new Etudiant("LAMDAKKI", "Dounia", 20, "3ème année", 15.5);
	        System.out.println(e.sePresenter());
	        System.out.println("Majeur ? " + e.estMajeur());
	        e.afficherProfil();
	    }

}
