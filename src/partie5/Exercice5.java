package partie5;

import java.util.TreeMap;

public class Exercice5 {

    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(101, "Ali");
        etudiants.put(150, "Sara");
        etudiants.put(90, "Amine");
        etudiants.put(200, "Lina");

        System.out.println("Liste triée :");

        for (Integer num : etudiants.keySet()) {

            System.out.println(num + " : " + etudiants.get(num));
        }

        System.out.println("\nPremier étudiant :");
        System.out.println(etudiants.firstEntry());

        System.out.println("\nDernier étudiant :");
        System.out.println(etudiants.lastEntry());

        System.out.println("\nNuméro supérieur à 100 :");

        for (Integer num : etudiants.tailMap(101).keySet()) {

            System.out.println(num + " : " + etudiants.get(num));
        }
    }
}

