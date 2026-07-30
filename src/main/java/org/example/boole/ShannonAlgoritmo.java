package org.example.boole;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.math.*;

public class ShannonAlgoritmo {

    // metodo que cuenta las apariciones de los caracteres en un texto
    public Map<Character, Integer> contarFrecuencias(String texto_a_analizar) {
        Map<Character, Integer> caracteres = new HashMap<>();

        // recorre el texto, convertido en una lista de caracteres
        for (char caracter : texto_a_analizar.toCharArray()) {
            // suma +1 si el caracter esta en el HASHMAP, sino lo coloca y por defecto lo deja en 1
            caracteres.put(caracter, caracteres.getOrDefault(caracter, 0) + 1);
        }

        return caracteres;
    }

    // metodo que calcula las probabilidades de aparicion de cada caracter de un texto
    public Map<Character, Double> calcularProbabilidades(Map<Character, Integer> frecuencias, int total_caracteres) {
        Map<Character, Double> probabilidades = new HashMap<>();

        // del HASHMAP de frecuencias, toma cada frecuencia y la divide por el total de caracteres, por cada caracter
        for (Map.Entry<Character, Integer> entry : frecuencias.entrySet()) {
            double probabilidad = (double) entry.getValue() / total_caracteres;
            probabilidades.put(entry.getKey(), probabilidad);
        }
        // devuelve un HASHMAP de todas las probabilidades por caracter
        return probabilidades;
    }

    // metodo para impresion de resultados
    public void mostrarResultados(Map<Character, Integer> frecuencias, Map<Character, Double> probabilidades) {
        System.out.println("Caracter | Frecuencia | Probabilidad aparicion");
        System.out.println("----------------------------------------------");

        for (Map.Entry<Character, Integer> entry : frecuencias.entrySet()) {
            char caracter = entry.getKey();
            int frecuencia = entry.getValue();
            double probabilidad = probabilidades.get(caracter);

            System.out.printf("   %c     |      %d     |           %.2f%%           ", caracter, frecuencia, probabilidad * 100);
            System.out.println();
        }

        // Extraer solo los valores de probabilidad para calcular la entropia
        List<Double> listaProbabilidades = new ArrayList<>(probabilidades.values());
        double entropiaShannon = calcularEntropia(listaProbabilidades);

        System.out.println("Resultado del calculo de entropia: ");
        System.out.printf("H = %f", entropiaShannon);
        System.out.println();
    }

    // metodo que ejecuta el algoritmo
    public void algoritmoShannon(String texto_a_analizar) {
        Map<Character, Integer> frecuencias = contarFrecuencias(texto_a_analizar);
        Map<Character, Double> probabilidades = calcularProbabilidades(frecuencias, texto_a_analizar.length());
        mostrarResultados(frecuencias, probabilidades);
    }

    public double calcularEntropia (List<Double> probabilidades_de_aparicion) {
        // Calcular entropia de Shannon usando la ecuación y la libreria Math de java
        // H = −∑ p(pi) log2(p(pi))
        double resultado_ecuacion = 0;
        for (int i = 0; i < probabilidades_de_aparicion.size(); i++) {
            double probabilidad = probabilidades_de_aparicion.get(i);
            resultado_ecuacion += ((probabilidad) * (Math.log(probabilidad)/Math.log(2)) );
        }
        resultado_ecuacion = (-1) * (resultado_ecuacion);
        return resultado_ecuacion;
    }

    public void comparacionTextos(String texto1, String texto2) {
        Map<Character, Integer> frecuencias_texto1 = contarFrecuencias(texto1);
        Map<Character, Integer> frecuencias_texto2 = contarFrecuencias(texto2);

        Map<Character, Double> probabilidades_texto1 = calcularProbabilidades(frecuencias_texto1, texto1.length());
        Map<Character, Double> probabilidades_texto2 = calcularProbabilidades(frecuencias_texto2, texto2.length());

        List<Double> listaProbabilidades_texto1 = new ArrayList<>(probabilidades_texto1.values());
        List<Double> listaProbabilidades_texto2 = new ArrayList<>(probabilidades_texto2.values());

        double entropia_texto1 = calcularEntropia(listaProbabilidades_texto1);
        double entropia_texto2 = calcularEntropia(listaProbabilidades_texto2);

        System.out.println("Resultados de la comparacion:");
        System.out.printf("Entropia Texto 1: %f%n", entropia_texto1);
        System.out.printf("Entropia Texto 2: %f%n", entropia_texto2);

        if (entropia_texto1 > entropia_texto2) {
            System.out.printf("El texto 1 tiene mayor entropia (%f) que el texto 2 (%f), por tanto, posee mayor incertidumbre e informacion (es menos repetitivo).%n", entropia_texto1, entropia_texto2);
        } else if (entropia_texto2 > entropia_texto1) {
            System.out.printf("El texto 2 tiene mayor entropia (%f) que el texto 1 (%f), por tanto, posee mayor incertidumbre e informacion (es menos repetitivo).%n", entropia_texto2, entropia_texto1);
        } else {
            System.out.println("Ambos textos tienen la misma entropia (misma cantidad de informacion o estructura equivalente).");
        }
    }
}
