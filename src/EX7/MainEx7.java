package EX7;

public class MainEx7 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(4, 6);
        Cercle c = new Cercle(3);

        r.afficherDescription();
        System.out.println("Surface rectangle : " + r.calculerSurface());
        System.out.println("Surface cercle : " + c.calculerSurface());
        r.comparerSurface(c);
    }
}
