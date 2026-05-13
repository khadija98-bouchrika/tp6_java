package partie3;

import java.util.HashSet;
import java.util.TreeSet;

public class Exercice3 {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        matieres.add("Java");
        matieres.add("Math");
        matieres.add("Physique");
        matieres.add("Java");

        System.out.println("HashSet :");

        for (String m : matieres) {
            System.out.println(m);
        }

        TreeSet<String> tri = new TreeSet<>(matieres);

        System.out.println("\nTreeSet trié :");

        for (String m : tri) {
            System.out.println(m);
        }
    }
}
