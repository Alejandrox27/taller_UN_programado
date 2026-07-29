package org.example.boole;

import java.util.Scanner;

public class Tablas_de_verdad {

    public void resolver_expresion_exhaustiva() {
        Scanner scanner = new Scanner(System.in);
        int expresion;

        System.out.println("Elegir la expresion para mostrar la tabla de verdad:");
        System.out.println("1. (A ∧ B) ∨ (¬C)");
        System.out.println("2. (A ⊕ B) ∧ C");
        System.out.println("3. (A ∨ B) ∧ (¬A ∨ C)");
        System.out.print(">> ");
        expresion = scanner.nextInt();

        switch (expresion) {
            case 1:
                System.out.println("A | B | C | D | (A ∧ B) ∨ (¬C)");
                System.out.println("-------------------------------");

                for (int i = 0; i < 16; i++) {

                    boolean condA = ((i/8)%2 == 1);
                    boolean condB = ((i/4)%2 == 1);
                    boolean condC = ((i/2)%2 == 1);
                    boolean condD = (i%2 == 1);


                    System.out.printf("%d | %d | %d | %d |     %d", (i/8)%2, (i/4)%2, (i/2)%2, i%2, (condA && condB) || (!condC) ? 1 : 0);
                    System.out.println();
                }

                break;
            case 2:
                break;
            case 3:
                break;
        }

    }

    public void resolver_expresion_especifica() {

    }
}
