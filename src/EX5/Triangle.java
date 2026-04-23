package EX5;

class Triangle extends Figure {
    private double a, b, c;

    public Triangle(double x, double y, double a, double b, double c) {
        super(x, y);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public void dessiner() {
        System.out.println("Dessin d'un triangle.");
    }

    
    public void redimensionner(double facteur) {
        if (facteur > 0) {
            a *= facteur;
            b *= facteur;
            c *= facteur;
        }
    }

    public double calculerPerimetre() {
        return a + b + c;
    }

    public double calculerSurface() {
        double s = calculerPerimetre() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
}
