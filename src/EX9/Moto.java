package EX9;

public class Moto extends Vehicule {
    private String typeMoto;

    public Moto(double vitesse, String typeMoto) {
        super(vitesse);
        this.typeMoto = typeMoto;
    }

    @Override
    public void demarrer() {
        System.out.println("La moto demarre.");
    }

    public void faireRoueArriere() {
        System.out.println("La moto fait une roue arriere !");
    }

    public void afficherTypeMoto() {
        System.out.println("Type de moto : " + typeMoto);
    }
}
