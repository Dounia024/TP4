package EX10;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;


public class MainEx10 {
	public static void main(String[] args) {
		
   List<Document> bibls = new ArrayList(); ;
	
	Document d1 = new Livre(11, "1984","jorg orwell",400, "Roman");
	Document d3 = new Livre(12, " ","Kafka",100, "Roman");
	Document d2 = new Magazine(2, "Science", "Auteur B", 5 , java.time.LocalDate.now());
	bibls.add(d1);
	bibls.add(d2);
	bibls.add(d3);
	
	for (Document d : bibls ) {
	    if (d.titre.equals("1984")) {
	        d.afficherInformations();
	    }
	}
	
	for (Document d : bibls) {
	    if (d.dispo) {
	        d.afficherInformations();
	    }
	}
	Document max = bibls.get(0);

	for (Document d : bibls) {
	    if (d.nombreEmprunts > max.nombreEmprunts) {
	        max = d;
	    }
	}
	System.out.println("Plus emprunte:");
	max.afficherInformations();	
	}