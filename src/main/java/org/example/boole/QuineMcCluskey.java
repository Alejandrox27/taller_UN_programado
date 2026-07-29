package org.example.boole;
import java.util.*;

public class QuineMcCluskey {
    public static String numABinario(int n, int numVars) {
        String bin = Integer.toBinaryString(n);
        while (bin.length() < numVars) {
            bin = "0" + bin;
        }
        return bin;
    }

    public static String seCombinan(String term1, String term2) {
        int diferencias = 0;
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < term1.length(); i++) {
            char b1 = term1.charAt(i);
            char b2 = term2.charAt(i);
            if (b1 != b2) {
                diferencias++;
                resultado.append("-");
            } else {
                resultado.append(b1);
            }
        }

        if (diferencias == 1) {
            return resultado.toString();
        }
        return null;
    }

    // 2. Lógica del Algoritmo Quine-McCluskey

    public static Map<String, Set<Integer>> encontrarImplicantesPrimos(Set<Integer> minterminos, int numVars) {
        // grupo inicial: término binario -> conjunto de mintérminos que representa
        Map<String, Set<Integer>> grupoActual = new HashMap<>();
        for (int m : minterminos) {
            Set<Integer> conjunto = new HashSet<>();
            conjunto.add(m);
            grupoActual.put(numABinario(m, numVars), conjunto);
        }

        Map<String, Set<Integer>> implicantesPrimos = new HashMap<>();

        while (!grupoActual.isEmpty()) {
            Map<String, Set<Integer>> combinados = new HashMap<>();
            Set<String> usados = new HashSet<>();
            List<String> terminos = new ArrayList<>(grupoActual.keySet());

            for (int i = 0; i < terminos.size(); i++) {
                for (int j = i + 1; j < terminos.size(); j++) {
                    String t1 = terminos.get(i);
                    String t2 = terminos.get(j);
                    String nuevo = seCombinan(t1, t2);

                    if (nuevo != null) {
                        usados.add(t1);
                        usados.add(t2);

                        Set<Integer> cubiertos = new HashSet<>(grupoActual.get(t1));
                        cubiertos.addAll(grupoActual.get(t2));

                        combinados.putIfAbsent(nuevo, new HashSet<>());
                        combinados.get(nuevo).addAll(cubiertos);
                    }
                }
            }

            // Los términos que NO se combinaron con nadie son implicantes primos
            for (String termino : terminos) {
                if (!usados.contains(termino)) {
                    implicantesPrimos.put(termino, grupoActual.get(termino));
                }
            }
            grupoActual = combinados;
        }

        return implicantesPrimos;
    }

    public static List<String> elegirImplicantesEsenciales(Map<String, Set<Integer>> implicantesPrimos, Set<Integer> minterminos) {
        Set<Integer> pendientes = new HashSet<>(minterminos);
        List<String> seleccionados = new ArrayList<>();

        // Paso 1: implicantes esenciales
        for (int m : new ArrayList<>(pendientes)) {
            List<String> cubridores = new ArrayList<>();
            for (Map.Entry<String, Set<Integer>> entry : implicantesPrimos.entrySet()) {
                if (entry.getValue().contains(m)) {
                    cubridores.add(entry.getKey());
                }
            }
            if (cubridores.size() == 1 && !seleccionados.contains(cubridores.get(0))) {
                seleccionados.add(cubridores.get(0));
            }
        }

        for (String t : seleccionados) {
            pendientes.removeAll(implicantesPrimos.get(t));
        }

        // Paso 2: cobertura golosa (greedy) de lo que falta
        while (!pendientes.isEmpty()) {
            String mejor = null;
            int maxCubiertos = -1;

            for (Map.Entry<String, Set<Integer>> entry : implicantesPrimos.entrySet()) {
                Set<Integer> interseccion = new HashSet<>(entry.getValue());
                interseccion.retainAll(pendientes);

                if (interseccion.size() > maxCubiertos) {
                    maxCubiertos = interseccion.size();
                    mejor = entry.getKey();
                }
            }

            if (maxCubiertos == 0) break;

            if (!seleccionados.contains(mejor)) {
                seleccionados.add(mejor);
            }
            pendientes.removeAll(implicantesPrimos.get(mejor));
        }

        return seleccionados;
    }

    public static String terminoAExpresion(String termino, List<String> nombresVariables) {
        List<String> literales = new ArrayList<>();
        for (int i = 0; i < termino.length(); i++) {
            char bit = termino.charAt(i);
            String var = nombresVariables.get(i);
            if (bit == '1') {
                literales.add(var);
            } else if (bit == '0') {
                literales.add("NOT " + var);
            }
        }
        if (literales.isEmpty()) {
            return "1"; // la función siempre es verdadera
        }
        return String.join(" AND ", literales);
    }

    // Clase auxiliar para devolver dos valores
    public static class ResultadoSimplificacion {
        public List<String> elegidos;
        public String expresion;
        public ResultadoSimplificacion(List<String> elegidos, String expresion) {
            this.elegidos = elegidos;
            this.expresion = expresion;
        }
    }

    public static ResultadoSimplificacion simplificar(Set<Integer> minterminos, int numVars, List<String> nombresVariables) {
        if (nombresVariables == null || nombresVariables.isEmpty()) {
            nombresVariables = Arrays.asList("A", "B", "C", "D", "E", "F").subList(0, numVars);
        }

        if (minterminos == null || minterminos.isEmpty()) {
            return new ResultadoSimplificacion(new ArrayList<>(), "0");
        }

        Map<String, Set<Integer>> implicantesPrimos = encontrarImplicantesPrimos(minterminos, numVars);
        List<String> elegidos = elegirImplicantesEsenciales(implicantesPrimos, minterminos);

        List<String> productos = new ArrayList<>();
        for (String t : elegidos) {
            productos.add("(" + terminoAExpresion(t, nombresVariables) + ")");
        }

        String expresion = String.join(" OR ", productos);
        return new ResultadoSimplificacion(elegidos, expresion);
    }

    // ---------------------------------------------------------
    // 3. Verificación: comparar tabla de verdad
    // ---------------------------------------------------------

    // Función equivalente a product([0, 1], repeat=num_vars)
    private static int[] generarComboBits(int numero, int numVars) {
        int[] combo = new int[numVars];
        for (int i = 0; i < numVars; i++) {
            combo[numVars - 1 - i] = (numero >> i) & 1;
        }
        return combo;
    }

    private static String comboAString(int[] combo) {
        StringBuilder sb = new StringBuilder();
        for (int b : combo) sb.append(b);
        return sb.toString();
    }

    public static Map<String, Integer> tablaDesdeMinterminos(Set<Integer> minterminos, int numVars) {
        Map<String, Integer> tabla = new TreeMap<>();
        int totalCombos = (int) Math.pow(2, numVars);
        for (int i = 0; i < totalCombos; i++) {
            tabla.put(comboAString(generarComboBits(i, numVars)), minterminos.contains(i) ? 1 : 0);
        }
        return tabla;
    }

    public static boolean evaluarTermino(String termino, int[] combo) {
        for (int i = 0; i < termino.length(); i++) {
            char bit = termino.charAt(i);
            if (bit == '0' && combo[i] != 0) return false;
            if (bit == '1' && combo[i] != 1) return false;
        }
        return true;
    }

    public static Map<String, Integer> tablaDesdeTerminos(List<String> terminos, int numVars) {
        Map<String, Integer> tabla = new TreeMap<>();
        int totalCombos = (int) Math.pow(2, numVars);
        for (int i = 0; i < totalCombos; i++) {
            int[] combo = generarComboBits(i, numVars);
            boolean match = false;
            for (String t : terminos) {
                if (evaluarTermino(t, combo)) {
                    match = true;
                    break;
                }
            }
            tabla.put(comboAString(combo), match ? 1 : 0);
        }
        return tabla;
    }

    public static boolean verificarEquivalencia(Set<Integer> minterminos, List<String> terminos, int numVars) {
        Map<String, Integer> original = tablaDesdeMinterminos(minterminos, numVars);
        Map<String, Integer> simplificada = tablaDesdeTerminos(terminos, numVars);
        return original.equals(simplificada);
    }

    public static void mostrarCaso(Set<Integer> minterminos, int numVars, List<String> nombresVariables) {
        if (nombresVariables == null || nombresVariables.isEmpty()) {
            nombresVariables = Arrays.asList("A", "B", "C", "D", "E", "F").subList(0, numVars);
        }

        List<Integer> minOrdenados = new ArrayList<>(minterminos);
        Collections.sort(minOrdenados);

        System.out.println("\nMinterminos: " + minOrdenados + "  (variables: " + String.join(", ", nombresVariables) + ")");

        ResultadoSimplificacion res = simplificar(minterminos, numVars, nombresVariables);
        System.out.println("Expresión simplificada: " + res.expresion);

        boolean sonIguales = verificarEquivalencia(minterminos, res.elegidos, numVars);
        System.out.println("Verificación: la tabla original y la simplificada son " + (sonIguales ? "IGUALES" : "DIFERENTES"));

        Map<String, Integer> original = tablaDesdeMinterminos(minterminos, numVars);
        Map<String, Integer> simplificada = tablaDesdeTerminos(res.elegidos, numVars);

        System.out.println(String.join("  ", nombresVariables) + " | Original | Simplificada");
        for (Map.Entry<String, Integer> entry : original.entrySet()) {
            String fila = String.join("  ", entry.getKey().split(""));
            System.out.println(fila + "  |    " + entry.getValue() + "      |     " + simplificada.get(entry.getKey()));
        }
    }

    public static void main(String[] args) {
        // --- Caso de prueba sugerido: 3 variables, minterminos {1, 3, 5, 7} ---
        Set<Integer> min1 = new HashSet<>(Arrays.asList(1, 3, 5, 7));
        mostrarCaso(min1, 3, Arrays.asList("A", "B", "C"));

        // --- Otro caso con 3 variables ---
        Set<Integer> min2 = new HashSet<>(Arrays.asList(0, 2, 4, 6));
        mostrarCaso(min2, 3, Arrays.asList("A", "B", "C"));

        // --- Caso con 4 variables ---
        Set<Integer> min3 = new HashSet<>(Arrays.asList(0, 1, 2, 3, 8, 9, 10, 11));
        mostrarCaso(min3, 4, Arrays.asList("A", "B", "C", "D"));
    }
}