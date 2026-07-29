package org.example.boole;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TestShannonAlgoritmo {

    public static void testContarFrecuencias() {
        ShannonAlgoritmo shannon = new ShannonAlgoritmo();
        String texto = "AAAAABBBCC";
        Map<Character, Integer> frecuencias = shannon.contarFrecuencias(texto);

        if (frecuencias.get('A') != 5) {
            throw new AssertionError("Frecuencia de A debe ser 5. Obtenido: " + frecuencias.get('A'));
        }
        if (frecuencias.get('B') != 3) {
            throw new AssertionError("Frecuencia de B debe ser 3. Obtenido: " + frecuencias.get('B'));
        }
        if (frecuencias.get('C') != 2) {
            throw new AssertionError("Frecuencia de C debe ser 2. Obtenido: " + frecuencias.get('C'));
        }
        System.out.println("  [PASO] testContarFrecuencias: Conteo de caracteres correcto.");
    }

    public static void testCalcularProbabilidades() {
        ShannonAlgoritmo shannon = new ShannonAlgoritmo();
        String texto = "AAAAABBBCC";
        Map<Character, Integer> frecuencias = shannon.contarFrecuencias(texto);
        Map<Character, Double> probs = shannon.calcularProbabilidades(frecuencias, texto.length());

        if (Math.abs(probs.get('A') - 0.5) > 0.0001) {
            throw new AssertionError("Probabilidad de A debe ser 0.5. Obtenido: " + probs.get('A'));
        }
        if (Math.abs(probs.get('B') - 0.3) > 0.0001) {
            throw new AssertionError("Probabilidad de B debe ser 0.3. Obtenido: " + probs.get('B'));
        }
        if (Math.abs(probs.get('C') - 0.2) > 0.0001) {
            throw new AssertionError("Probabilidad de C debe ser 0.2. Obtenido: " + probs.get('C'));
        }
        System.out.println("  [PASO] testCalcularProbabilidades: Probabilidades calculadas correctamente.");
    }

    public static void testCalcularEntropiaEquiprobable() {
        ShannonAlgoritmo shannon = new ShannonAlgoritmo();
        String texto = "ABCD"; // 4 caracteres distintos equiprobables
        Map<Character, Integer> frecuencias = shannon.contarFrecuencias(texto);
        Map<Character, Double> probs = shannon.calcularProbabilidades(frecuencias, texto.length());
        double H = shannon.calcularEntropia(new ArrayList<>(probs.values()));

        // H para 4 simbolos equiprobables es log2(4) = 2.0
        if (Math.abs(H - 2.0) > 0.0001) {
            throw new AssertionError("Entropia para 'ABCD' debe ser 2.0. Obtenido: " + H);
        }
        System.out.println("  [PASO] testCalcularEntropiaEquiprobable: Entropia de 4 simbolos equiprobables = 2.0.");
    }

    public static void testCalcularEntropiaMonotono() {
        ShannonAlgoritmo shannon = new ShannonAlgoritmo();
        String texto = "AAAAA"; // Un solo simbolo
        Map<Character, Integer> frecuencias = shannon.contarFrecuencias(texto);
        Map<Character, Double> probs = shannon.calcularProbabilidades(frecuencias, texto.length());
        double H = shannon.calcularEntropia(new ArrayList<>(probs.values()));

        // H para un solo simbolo es 0.0
        if (Math.abs(H - 0.0) > 0.0001) {
            throw new AssertionError("Entropia para 'AAAAA' debe ser 0.0. Obtenido: " + H);
        }
        System.out.println("  [PASO] testCalcularEntropiaMonotono: Entropia de texto constante = 0.0.");
    }

    public static void testComparacionTextos() {
        ShannonAlgoritmo shannon = new ShannonAlgoritmo();
        String textoMayorIncertidumbre = "ABCD";
        String textoMenorIncertidumbre = "AAAA";

        System.out.println("  [EJECUCION] Prueba de comparacion entre dos textos:");
        shannon.comparacionTextos(textoMayorIncertidumbre, textoMenorIncertidumbre);
        System.out.println("  [PASO] testComparacionTextos: Comparacion ejecutada correctamente.");
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   PRUEBAS UNITARIAS: ALGORITMO DE SHANNON");
        System.out.println("==========================================");

        testContarFrecuencias();
        testCalcularProbabilidades();
        testCalcularEntropiaEquiprobable();
        testCalcularEntropiaMonotono();
        testComparacionTextos();

        System.out.println("\nTodas las pruebas de ShannonAlgoritmo se ejecutaron con exito.\n");
    }
}
