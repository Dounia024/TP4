package EX9;

public abstract class Vehicule {
    protected double vitesse;

    public Vehicule(double vitesse) {
        this.vitesse = vitesse;
    }

    public void accelerer(double valeur) {
        if (valeur > 0) vitesse += valeur;
    }

    public void freiner(double valeur) {
        if (valeur > 0) vitesse = Math.max(0, vitesse - valeur);
    }

    public abstract void demarrer();
}
