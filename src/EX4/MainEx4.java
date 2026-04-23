package EX4;

public class MainEx4 {
    public static void main(String[] args) {
        Animal[] animaux = { new Chien(), new Chat() };

        for (Animal a : animaux) {
            a.crier();
            a.manger();
            a.dormir();
            System.out.println("	");
        }
    }
}
