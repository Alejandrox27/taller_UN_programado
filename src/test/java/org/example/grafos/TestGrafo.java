package org.example.grafos;

import java.util.List;

public class TestGrafo {

    public static void testCreacionGrafoYAristas() {
        Grafo g = new Grafo();
        g.addEdge("A", "B", 5);

        if (!g.vertices.containsKey("A") || !g.vertices.containsKey("B")) {
            throw new AssertionError("El grafo debe contener los vértices A y B.");
        }
        if (g.vertices.get("A").size() != 1 || !g.vertices.get("A").get(0).destino.equals("B")) {
            throw new AssertionError("El vértice A debe tener una arista hacia B.");
        }
        if (g.vertices.get("B").size() != 1 || !g.vertices.get("B").get(0).destino.equals("A")) {
            throw new AssertionError("El grafo debe ser no dirigido (B debe tener arista hacia A).");
        }
        System.out.println("  ✅ testCreacionGrafoYAristas: PASÓ");
    }

    public static void testDijkstraGrafoSencillo() {
        Grafo g = new Grafo();
        g.addEdge("A", "B", 1);
        g.addEdge("B", "C", 2);
        g.addEdge("A", "C", 4);

        Grafo.ResultadoDijkstra res = g.dijkstra("A");

        int distC = res.distancias.get("C");
        if (distC != 3) {
            throw new AssertionError("La distancia más corta A -> C debe ser 3. Obtenido: " + distC);
        }

        List<String> camino = Grafo.reconstruirCamino(res.anterior, "A", "C");
        List<String> esperado = List.of("A", "B", "C");
        if (!esperado.equals(camino)) {
            throw new AssertionError("El camino esperado A -> B -> C no coincide. Obtenido: " + camino);
        }
        System.out.println("  ✅ testDijkstraGrafoSencillo: PASÓ");
    }

    public static void testGrafoDesconectado() {
        Grafo g = new Grafo();
        g.addEdge("A", "B", 2);
        g.addEdge("C", "D", 3); // Componentes desconectados

        Grafo.ResultadoDijkstra res = g.dijkstra("A");

        int distC = res.distancias.get("C");
        if (distC != Integer.MAX_VALUE) {
            throw new AssertionError("La distancia a un nodo desconectado C debe ser Integer.MAX_VALUE.");
        }

        List<String> camino = Grafo.reconstruirCamino(res.anterior, "A", "C");
        if (camino != null) {
            throw new AssertionError("El camino a un nodo inalcanzable C debe ser null.");
        }
        System.out.println("  ✅ testGrafoDesconectado: PASÓ");
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("       PRUEBAS UNITARIAS: GRAFO.JAVA");
        System.out.println("==========================================");

        testCreacionGrafoYAristas();
        testDijkstraGrafoSencillo();
        testGrafoDesconectado();

        System.out.println("\nTodas las pruebas de Grafo.java se ejecutaron con éxito. ✅\n");
    }
}
