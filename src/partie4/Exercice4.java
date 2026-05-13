package partie4;

import java.util.HashMap;

public class Exercice4 {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        notes.put("Ali", 14.5);
        notes.put("Sara", 17.0);
        notes.put("Amine", 12.0);

        System.out.println("Toutes les notes :");

        for (String nom : notes.keySet()) {

            System.out.println(nom + " : " + notes.get(nom));
        }

        System.out.println("\nNote de Sara :");
        System.out.println(notes.get("Sara"));

        notes.put("Ali", 16.0);

        System.out.println("\nAprès modification :");

        for (String nom : notes.keySet()) {

            System.out.println(nom + " : " + notes.get(nom));
        }

        notes.remove("Amine");

        double somme = 0;

        for (double note : notes.values()) {

            somme = somme + note;
        }

        double moyenne = somme / notes.size();

        System.out.println("\nMoyenne générale : " + moyenne);
    }
}

