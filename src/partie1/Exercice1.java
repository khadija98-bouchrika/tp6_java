package partie1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Exercice1 {

    public static void main(String[] args) {

        ArrayList<Etudiant> liste = new ArrayList<>();

        liste.add(new Etudiant(1, "Ali", 12.5));
        liste.add(new Etudiant(2, "Sara", 17.0));
        liste.add(new Etudiant(3, "Yassine", 14.5));
        liste.add(new Etudiant(4, "Lina", 15.0));
        liste.add(new Etudiant(5, "Amine", 18.0));

        System.out.println("Liste des étudiants :");

        for (Etudiant e : liste) {
            System.out.println(e);
        }

        System.out.println("\nRecherche par nom :");

        for (Etudiant e : liste) {

            if (e.nom.equals("Sara")) {
                System.out.println(e);
            }
        }

        System.out.println("\nSuppression de l'étudiant id = 3");

        liste.removeIf(e -> e.id == 3);

        for (Etudiant e : liste) {
            System.out.println(e);
        }

        Collections.sort(liste, Comparator.comparingDouble(e -> e.moyenne));

        System.out.println("\nTri par moyenne :");

        for (Etudiant e : liste) {
            System.out.println(e);
        }

        Etudiant meilleur = liste.get(liste.size() - 1);

        System.out.println("\nMeilleure moyenne :");
        System.out.println(meilleur);
    }
}

