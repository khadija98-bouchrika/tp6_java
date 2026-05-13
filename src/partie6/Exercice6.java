package partie6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Exercice6 {

    public static void main(String[] args) {

        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("111", "Java", "Ali", 2020));
        livres.add(new Livre("222", "Python", "Sara", 2021));
        livres.add(new Livre("333", "C++", "Amine", 2019));

        HashSet<String> categories = new HashSet<>();

        categories.add("Programmation");
        categories.add("Informatique");

        HashMap<String, String> emprunts = new HashMap<>();

        emprunts.put("Yassine", "Java");
        emprunts.put("Lina", "Python");

        System.out.println("Liste des livres :");

        for (Livre l : livres) {
            System.out.println(l);
        }

        System.out.println("\nRecherche du livre Java :");

        for (Livre l : livres) {

            if (l.titre.equals("Java")) {
                System.out.println(l);
            }
        }

        System.out.println("\nSuppression du livre C++");

        livres.removeIf(l -> l.titre.equals("C++"));

        System.out.println("\nLivres disponibles :");

        for (Livre l : livres) {
            System.out.println(l);
        }

        System.out.println("\nRapport final :");

        System.out.println("Catégories : " + categories);

        System.out.println("Emprunts :");

        for (String etudiant : emprunts.keySet()) {

            System.out.println(etudiant + " -> " + emprunts.get(etudiant));
        }
    }
}

