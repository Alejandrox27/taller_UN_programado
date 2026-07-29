package org.example.boole;

public class TestTablasDeVerdad {

    public static void testExpresion1() {
        // Expresion 1: (A AND B) OR (NOT C)
        // Probamos con A=1, B=1, C=0 -> (1 AND 1) OR (NOT 0) = true
        boolean condA = true, condB = true, condC = false, condD = false;
        boolean res = (condA && condB) || !condC;
        if (!res) {
            throw new AssertionError("Fallo en la evaluacion de Expresion 1 para A=1, B=1, C=0.");
        }

        // Probamos con A=0, B=1, C=1 -> (0 AND 1) OR (NOT 1) = false
        condA = false; condB = true; condC = true;
        res = (condA && condB) || !condC;
        if (res) {
            throw new AssertionError("Fallo en la evaluacion de Expresion 1 para A=0, B=1, C=1.");
        }

        System.out.println("  [PASO] testExpresion1: Evaluacion correcta de (A AND B) OR (NOT C)");
    }

    public static void testExpresion2() {
        // Expresion 2: (A XOR B) AND C
        // Probamos con A=1, B=0, C=1 -> (1 XOR 0) AND 1 = true
        boolean condA = true, condB = false, condC = true;
        boolean res = (condA ^ condB) && condC;
        if (!res) {
            throw new AssertionError("Fallo en la evaluacion de Expresion 2 para A=1, B=0, C=1.");
        }

        // Probamos con A=1, B=1, C=1 -> (1 XOR 1) AND 1 = false
        condA = true; condB = true; condC = true;
        res = (condA ^ condB) && condC;
        if (res) {
            throw new AssertionError("Fallo en la evaluacion de Expresion 2 para A=1, B=1, C=1.");
        }

        System.out.println("  [PASO] testExpresion2: Evaluacion correcta de (A XOR B) AND C");
    }

    public static void testExpresion3() {
        // Expresion 3: (A OR B) AND (NOT A OR C)
        // Probamos con A=1, B=0, C=1 -> (1 OR 0) AND (0 OR 1) = true
        boolean condA = true, condB = false, condC = true;
        boolean res = (condA || condB) && (!condA || condC);
        if (!res) {
            throw new AssertionError("Fallo en la evaluacion de Expresion 3 para A=1, B=0, C=1.");
        }

        // Probamos con A=1, B=0, C=0 -> (1 OR 0) AND (0 OR 0) = false
        condA = true; condB = false; condC = false;
        res = (condA || condB) && (!condA || condC);
        if (res) {
            throw new AssertionError("Fallo en la evaluacion de Expresion 3 para A=1, B=0, C=0.");
        }

        System.out.println("  [PASO] testExpresion3: Evaluacion correcta de (A OR B) AND (NOT A OR C)");
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     PRUEBAS UNITARIAS: TABLAS DE VERDAD");
        System.out.println("==========================================");

        testExpresion1();
        testExpresion2();
        testExpresion3();

        System.out.println("\nTodas las pruebas de Tablas_de_verdad se ejecutaron con exito.\n");
    }
}
