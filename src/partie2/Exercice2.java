package partie2;

import java.util.LinkedList;

public class Exercice2 {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        file.add(new Client(1, "Ali"));
        file.add(new Client(2, "Sara"));
        file.add(new Client(3, "Amine"));

        System.out.println("La file :");

        for (Client c : file) {
            System.out.println(c);
        }

        System.out.println("\nPremier client servi :");
        System.out.println(file.removeFirst());

        file.addLast(new Client(4, "Lina"));

        System.out.println("\nNouvelle file :");

        for (Client c : file) {
            System.out.println(c);
        }

        System.out.println("\nClient en tête :");
        System.out.println(file.getFirst());
    }
}

