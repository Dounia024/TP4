package EX3;

class CompteCourant extends Compte {

    private double decouvertAutorise;

        public CompteCourant(double soldeInitial, double decouvertAutorise) {
        super(soldeInitial);
        this.decouvertAutorise = decouvertAutorise;
    }

   
    public void autoriserDecouvert(double montant) {
        this.decouvertAutorise = montant;
    }

   
    public void retirer(double montant) {
        if (montant > 0 && solde - montant >= -decouvertAutorise) {
            solde -= montant;
        } else {
            System.out.println("Dépassement du découvert autorisé !");
        }
    }


    public double calculerFrais() {
        return Math.abs(solde) * 0.02; 
    }

   
   
    public void afficher() {
    	 System.out.println("Compte Courant - Solde : " + solde + ", Decouvert autorise : " + decouvertAutorise);
    }
}
 