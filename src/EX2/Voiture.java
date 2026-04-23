package EX2;

class Voiture extends Vehicule {
    private int nombrePortes;
    private String carburant;

    public Voiture(String marque, int nombrePortes, String carburant) {
        super(marque);
        this.nombrePortes = nombrePortes;
        this.carburant = carburant;
    }

    public void afficherDetails() {
        afficherMarque();
        System.out.println("Nombre de portes : " + nombrePortes);
        System.out.println("Carburant : " + carburant);
    }

    public void klaxonner() {
        System.out.println("Touut touut !");
    }
}
