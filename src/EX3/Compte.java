package EX3;

class Compte {
    protected double solde;

    public Compte(double soldeInitial) {
        this.solde = soldeInitial;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            this.solde += montant;
            System.out.println("Depot de " + montant + " effectue avec succes.");
        } else {
            System.out.println("Montant invalide pour le depot.");
        }
    }

    public void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Montant invalide pour le retrait.");
        } else if (montant > this.solde) {
            System.out.println("Retrait impossible : solde insuffisant.");
        } else {
            this.solde -= montant;
            System.out.println("Retrait de " + montant + " effectue avec succes.");
        }
    }

    public double consulterSolde() {
        return this.solde;
    }

    public void afficher() {
        System.out.println("Compte standard");
        System.out.println("Solde actuel : " + this.solde + " DH");
    }
}