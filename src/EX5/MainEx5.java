package EX5;

public class MainEx5 {
    public static void main(String[] args) {
        Figure[] figures = {
            new Cercle(0, 0, 5),
            new Triangle(1, 1, 3, 4, 5)
        };

        for (Figure f : figures) {
            f.dessiner();
            f.deplacer(2, 3);
            f.redimensionner(2);
            System.out.println("	");
        }
    }
}