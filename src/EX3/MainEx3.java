package EX3;

public class MainEx3 {
    public static void main(String[] args) {
        CompteCourant cc = new CompteCourant(1000, 300);
        cc.retirer(1200);
        cc.afficher();

        CompteEpargne ce = new CompteEpargne(2000, 5);
        ce.ajouterInterets();
        ce.afficher();
    }
}