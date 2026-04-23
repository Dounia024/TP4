package EX10;
import java.time.LocalDate;

public class Magazine extends Document implements Empruntable {
	private int num;
	private LocalDate datePublication;
	
	public Magazine(int id,String titre,String auteur,int num , LocalDate datePublication) {
		super(id, titre, auteur);
		this.num = num ;
		this.datePublication = datePublication;
	}

	public int calculerDureeEmpruntMax() {
		return 7;
	}

    public boolean estDisponible() {
        return dispo;
    }

    public void reserver() {
        if (dispo) {
            dispo = false;
            System.out.println("Magazine reserve");
        } else {
            System.out.println("Magazine non disponible");
        }
    }
    
    public boolean estRecent() {
        return datePublication.isAfter(LocalDate.now().minusMonths(3));
    }

    public void afficherEdition() {
        afficherInformations();
        System.out.println("Numero: " + num);
        System.out.println("Date de publication: " + datePublication);
    }
}
