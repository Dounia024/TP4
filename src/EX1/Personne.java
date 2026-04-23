package EX1;

	class Personne {
	    protected String nom;
	    protected String prenom;
	    protected int age;

	    public Personne(String nom, String prenom, int age) {
	        this.nom = nom;
	        this.prenom = prenom;
	        this.age = age;
	    }

	    public void afficherInformations() {
	        System.out.println("Nom : " + nom + ",Prenom :" + prenom + ",Age :" + age);
	    }

	    public boolean estMajeur() {
	        return age >= 18;
	    }

	    public String sePresenter() {
	        return "Je suis " + prenom + " " + nom + ", j'ai " + age + " ans.";
	    }
	}

