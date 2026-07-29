package org.example.boole;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.math.*;

public class ShannonAlgoritmo {

    public void tabla_de_simbolos(String texto_a_analizar) {
        Map<Character, Integer> caracteres = new HashMap<>();
        int total_caracteres = texto_a_analizar.length();
        List<Double> probabilidades_de_aparicion = new ArrayList<>();

        for (char caracter : texto_a_analizar.toCharArray()) {
            caracteres.put(caracter, caracteres.getOrDefault(caracter, 0) + 1);
        }



        System.out.println("Caracter | Frecuencia | Probabilidad aparición");
        System.out.println("----------------------------------------------");
        for (Map.Entry<Character, Integer> entry : caracteres.entrySet()) {
            char caracter = entry.getKey();
            int frecuencia = entry.getValue();
            double probabilidad = (double) frecuencia / total_caracteres;

            probabilidades_de_aparicion.add(probabilidad);

            System.out.printf("   %c     |      %d     |           %.2f%%           ", caracter, frecuencia, probabilidad * 100);
            System.out.println();
        }

        // Calcular entropia de Shannon usando la ecuación y la libreria Math de java
        

    }
}
