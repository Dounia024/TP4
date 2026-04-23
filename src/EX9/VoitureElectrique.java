package EX9;

public class VoitureElectrique extends Vehicule implements Electrique {
    private double autonomie;

    public VoitureElectrique(double vitesse, double autonomie) {
        super(vitesse);
        this.autonomie = autonomie;
    }

    public void demarrer() {
        System.out.println("La voiture electrique demarre silencieusement.");
    }

    public void charger() {
        System.out.println("La voiture electrique est en charge.");
    }

    public void verifierBatterie() {
        System.out.println("Batterie verifiee.");
    }

    public void afficherAutonomie() {
        System.out.println("Autonomie : " + autonomie + " km");
    }

    public void optimiserConsommation() {
        System.out.println("Mode economie d'energie active.");
    }
}
