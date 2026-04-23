package EX5;

class Cercle extends Figure {
    private double rayon;

    public Cercle(double x, double y, double rayon) {
        super(x, y);
        this.rayon = rayon;
    }

    public void dessiner() {
        System.out.println("Je dessine un cercle centré en (" + x + ", " + y + ") avec un rayon de " + rayon + ".");
    }

    public void redimensionner(double facteur) {
        if (facteur > 0) {
            this.rayon *= facteur;
            System.out.println("Le cercle a été redimensionné. Nouveau rayon : " + rayon);
        } else {
            System.out.println("Impossible de redimensionner : le facteur doit être positif.");
        }
    }

    public double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }

    public double calculerSurface() {
        return Math.PI * rayon * rayon;
    }

    public void afficherInformations() {
        System.out.println("   Cercle    ");
        System.out.println("Centre : (" + x + ", " + y + ")");
        System.out.println("Rayon : " + rayon);
        System.out.println("Périmètre : " + calculerPerimetre());
        System.out.println("Surface : " + calculerSurface());
    }
}