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
                crearTabla("(A ∧ B) ∨ (¬C)", (a,b,c,d) -> (a && b) || !c);
                break;
            case 2:
                crearTabla("(A ⊕ B) ∧ C", (a,b,c,d) -> (a ^ b) && c);
                break;
            case 3:
                crearTabla("(A ∨ B) ∧ (¬A ∨ C)", (a,b,c,d) -> (a||b) && ((!a) || c));
                break;
        }
    }

    // Se usa un FunctionalInterface para evaluar una función simplemente colocandola
    // dentro de la expresión (a,b,c,d) -> (a && b) || !c
    // expresion.evaluar() toma 4 valores que se pasan dentro del paréntesis
    // esa función evalua dependiendo de la expresión que se le haya dado, en este caso: -> (a && b) || !c
    // finalmente devuelve el resultado de usar los parámetros en la expresión
    @FunctionalInterface
    interface ExpresionBooleana {
        boolean evaluar(boolean a, boolean b, boolean c, boolean d);
    }

    // Método para imprimir la tabla de verdad
    /*
    * El numero de la letra D se saca con: (i % 2) porque siempre intercala entre 1 y 0, por esto
    * se saca el modulo de i para 2 simplemente
    *
    * El número de la letra C cambia cada 2 pasos, entonces primero se divide 2 y luego modulo 2 (0,0,1,1,0,0,...)
    *
    * El número de la letra B cambia cada 4 pasos, por lo que se divide en 4 y modeulo 2 (0,0,0,0,1,1,1,1,0,...)
    *
    * El número de la letra A cambia cada 8 pasos, en la primera mitad es 0 y en la otra mitad es 1 siempre
    * por tanto se hace lo mismo pero dividiendo en 8 y luego modulo 0
    * */
    public static void crearTabla(String titulo, ExpresionBooleana expresion) {
        System.out.println("A | B | C | D | " + titulo);
        System.out.println("-------------------------------");

        for (int i = 0; i < 16; i++) {
            boolean condA = ((i / 8) % 2 == 1);
            boolean condB = ((i / 4) % 2 == 1);
            boolean condC = ((i / 2) % 2 == 1);
            boolean condD = ((i % 2) == 1);

            boolean resultado = expresion.evaluar(condA, condB, condC, condD);

            System.out.printf("%d | %d | %d | %d |     %d", (i / 8) % 2, (i / 4) % 2, (i / 2) % 2, i % 2, resultado ? 1 : 0);
            System.out.println();

        }
        System.out.println();

    }

    // se usa la sobrecarga para usar la misma función de crear tabla, pero esta
    // se le pasan más parametros para una busqueda más especifica
    // se evalua solo para esos 4 valores (1/0)
    // y simplemente se imprimen
    public static void crearTabla(String titulo, ExpresionBooleana expresion, int a, int b, int c, int d) {
        boolean condA = a == 1;
        boolean condB = b == 1;
        boolean condC = c == 1;
        boolean condD = d == 1;

        boolean resultado = expresion.evaluar(condA, condB, condC, condD);


        System.out.println("A | B | C | D | " + titulo);
        System.out.println("-------------------------------");
        System.out.printf("%d | %d | %d | %d |     %d", a, b, c, d, resultado ? 1 : 0);
        System.out.println();
    }

    public void resolver_expresion_especifica() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor, inserte los datos para a,b,c, y d");

        System.out.println("A:");
        System.out.print(">> ");
        int A = scanner.nextInt();
        System.out.println();

        System.out.println("B:");
        System.out.print(">> ");
        int B = scanner.nextInt();
        System.out.println();

        System.out.println("C:");
        System.out.print(">> ");
        int C = scanner.nextInt();
        System.out.println();

        System.out.println("D:");
        System.out.print(">> ");
        int D = scanner.nextInt();
        System.out.println();

        int expresion;

        System.out.println("Elegir la expresion para mostrar su resultado:");
        System.out.println("1. (A ∧ B) ∨ (¬C)");
        System.out.println("2. (A ⊕ B) ∧ C");
        System.out.println("3. (A ∨ B) ∧ (¬A ∨ C)");
        System.out.print(">> ");
        expresion = scanner.nextInt();

        switch (expresion) {
            case 1:
                crearTabla("(A ∧ B) ∨ (¬C)", (a,b,c,d) -> (a && b) || !c, A, B, C, D);
                break;
            case 2:
                crearTabla("(A ⊕ B) ∧ C", (a,b,c,d) -> (a ^ b) && c, A, B, C, D);
                break;
            case 3:
                crearTabla("(A ∨ B) ∧ (¬A ∨ C)", (a,b,c,d) -> (a||b) && ((!a) || c), A, B, C, D);
                break;
        }


    }

    public void menu () {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seleccionar lo que desea: ");
        System.out.println("1. Mostrar tabla de verdad para una expresion");
        System.out.println("2. Mostrar el resultado de una expresión dados A,B,C y D");
        System.out.print(">> ");


        int opcion = scanner.nextInt();
        System.out.println();

        switch (opcion) {
            case 1:
                resolver_expresion_exhaustiva();
                break;
            case 2:
                resolver_expresion_especifica();
                break;
        }
    }
}
