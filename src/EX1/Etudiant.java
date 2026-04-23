package EX1;

class Etudiant extends Personne {
    private String niveauEtude;
    private double moyenne;

    public Etudiant(String nom, String prenom, int age, String niveauEtude, double moyenne) {
        super(nom, prenom, age);
        this.niveauEtude = niveauEtude;
        this.moyenne = moyenne;
    }

    public String calculerMention() {
        if (moyenne >= 16) return "Très Bien";
        if (moyenne >= 14) return "Bien";
        if (moyenne >= 12) return "Assez Bien";
        if (moyenne >= 10) return "Passable";
        return "Ajourné";
    }

    public boolean estAdmis() {
        return moyenne >= 10;
    }

    public void afficherProfil() {
        afficherInformations();
        System.out.println("Niveau d'étude : " + niveauEtude);
        System.out.println("Moyenne : " + moyenne);
        System.out.println("Mention : " + calculerMention());
        System.out.println("Admis : " + (estAdmis() ? "Oui" : "Non"));
    }
}