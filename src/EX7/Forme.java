package EX7;

abstract class Forme {
    public abstract double calculerSurface();

    public void afficherDescription() {
        System.out.println("Je suis une forme géométrique.");
    }

    public void comparerSurface(Forme f) {
        double s1 = this.calculerSurface();
        double s2 = f.calculerSurface();

        if (s1 > s2) {
            System.out.println("Cette forme a une surface plus grande.");
        } else if (s1 < s2) {
            System.out.println("Cette forme a une surface plus petite.");
        } else {
            System.out.println("Les deux formes ont la même surface.");
        }
    }
}
