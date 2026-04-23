package EX2;

public class MainEx2 {
    public static void main(String[] args) {
        Voiture v = new Voiture("Toyota", 4, "Essence");
        v.afficherDetails();
        v.demarrer();
        v.klaxonner();
        v.arreter();

        System.out.println("\nAnalyse : sans super(marque), la compilation echoue car Vehicule n'a pas de constructeur vide.");
    }
}