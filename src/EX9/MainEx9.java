package EX9;

public class MainEx9 {
    public static void main(String[] args) {
        VoitureElectrique ve = new VoitureElectrique(0, 350);
        ve.demarrer();
        ve.charger();
        ve.verifierBatterie();
        ve.afficherAutonomie();

        Moto m = new Moto(0, "Sport");
        m.demarrer();
        m.faireRoueArriere();
        m.afficherTypeMoto();
    }
}
