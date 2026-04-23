package EX2;

 class Vehicule {
    protected String marque;

    public Vehicule(String marque) {
        this.marque = marque;
    }

    public void afficherMarque() {
        System.out.println("Marque : " + marque);
    }

    public void demarrer() {
        System.out.println("Le vehicule demarre.");
    }

    public void arreter() {
        System.out.println("Le vehicule s'arrete.");
    }
}
