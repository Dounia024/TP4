package EX10;

public abstract class Document {
	protected int id;
	protected String titre;
	protected String auteur ;
	protected boolean dispo;
	protected int nombreEmprunts = 0;
	
	public Document(int id,String titre,String auteur) {
		 this.id= id ;
		 this.auteur= auteur;
		 this.titre = titre;
		 this.dispo = true;
	}
	
    public void emprunter() {
        if (dispo) {
            dispo = false;
            nombreEmprunts++;
            System.out.println("Document emprunte.");
        } else {
            System.out.println("Document deja emprunte !");
        }
    }
    
    public void retourner() {
        dispo = true;
        System.out.println("Document retourne.");
    }
	
    public void afficherInformations() {
        System.out.println("ID : " + id);
        System.out.println("Titre : " + titre);
        System.out.println("Auteur : " + auteur);
        System.out.println("Disponible : " + dispo);
    }
    
    public abstract int calculerDureeEmpruntMax();
	

}