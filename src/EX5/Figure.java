package EX5;

class Figure {
    protected double x;
    protected double y;

    public Figure(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void dessiner() {
        System.out.println("Je dessine une figure aux coordonnées (" + x + ", " + y + ").");
    }

    public void deplacer(double dx, double dy) {
        this.x += dx;
        this.y += dy;
        System.out.println("La figure a été déplacée vers la nouvelle position (" + x + ", " + y + ").");
    }

    public void redimensionner(double facteur) {
        if (facteur > 0) {
            System.out.println("La figure a été redimensionnée avec un facteur de " + facteur + ".");
        } else {
            System.out.println("Le facteur de redimensionnement doit être positif.");
        }
    }
}