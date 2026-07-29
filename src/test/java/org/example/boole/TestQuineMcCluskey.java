package org.example.boole;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestQuineMcCluskey {

    public static void testNumABinario() {
        String b1 = QuineMcCluskey.numABinario(3, 3);
        if (!"011".equals(b1)) {
            throw new AssertionError("Conversion numABinario(3, 3) debe ser '011'. Obtenido: " + b1);
        }

        String b2 = QuineMcCluskey.numABinario(5, 4);
        if (!"0101".equals(b2)) {
            throw new AssertionError("Conversion numABinario(5, 4) debe ser '0101'. Obtenido: " + b2);
        }
        System.out.println("  [PASO] testNumABinario: Conversión a binario con padding correcto.");
    }

    public static void testSeCombinan() {
        String res1 = QuineMcCluskey.seCombinan("001", "011");
        if (!"0-1".equals(res1)) {
            throw new AssertionError("Combinacion de '001' y '011' debe ser '0-1'. Obtenido: " + res1);
        }

        String res2 = QuineMcCluskey.seCombinan("001", "111");
        if (res2 != null) {
            throw new AssertionError("Terminos con 2 diferencias no deben combinarse. Obtenido: " + res2);
        }
        System.out.println("  [PASO] testSeCombinan: Deteccion de combinaciones binarias correcta.");
    }

    public static void testSimplificacionEquivalencia3Vars() {
        Set<Integer> minterminos = new HashSet<>(Arrays.asList(1, 3, 5, 7));
        int numVars = 3;
        List<String> nombresVars = Arrays.asList("A", "B", "C");

        QuineMcCluskey.ResultadoSimplificacion res = QuineMcCluskey.simplificar(minterminos, numVars, nombresVars);
        boolean equivalente = QuineMcCluskey.verificarEquivalencia(minterminos, res.elegidos, numVars);

        if (!equivalente) {
            throw new AssertionError("La tabla de verdad simplificada debe ser equivalente a la original.");
        }
        System.out.println("  [PASO] testSimplificacionEquivalencia3Vars: Expresion simplificada y verificada.");
    }

    public static void testSimplificacionEquivalencia4Vars() {
        Set<Integer> minterminos = new HashSet<>(Arrays.asList(0, 1, 2, 3, 8, 9, 10, 11));
        int numVars = 4;
        List<String> nombresVars = Arrays.asList("A", "B", "C", "D");

        QuineMcCluskey.ResultadoSimplificacion res = QuineMcCluskey.simplificar(minterminos, numVars, nombresVars);
        boolean equivalente = QuineMcCluskey.verificarEquivalencia(minterminos, res.elegidos, numVars);

        if (!equivalente) {
            throw new AssertionError("La tabla de verdad simplificada de 4 variables debe ser equivalente a la original.");
        }
        System.out.println("  [PASO] testSimplificacionEquivalencia4Vars: Expresion simplificada de 4 variables verificada.");
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   PRUEBAS UNITARIAS: QUINE-MCCLUSKEY");
        System.out.println("==========================================");

        testNumABinario();
        testSeCombinan();
        testSimplificacionEquivalencia3Vars();
        testSimplificacionEquivalencia4Vars();

        System.out.println("\nTodas las pruebas de QuineMcCluskey se ejecutaron con exito.\n");
    }
}
