package org.example.grafos;

import java.util.List;

public class TestDijkstra {

    private static Grafo construirGrafoEjemplo() {
        Grafo g = new Grafo();
        g.addEdge("Portal", "Calle26", 12);
        g.addEdge("Portal", "Museo", 5);
        g.addEdge("Museo", "Calle26", 8);
        g.addEdge("Calle26", "Centro", 6);
        g.addEdge("Museo", "Centro", 15);
        g.addEdge("Centro", "Universidad", 9);
        g.addEdge("Calle26", "Universidad", 20);
        g.addEdge("Universidad", "Parque", 7);
        g.addEdge("Museo", "Estadio", 10);
        g.addEdge("Estadio", "Centro", 4);
        g.addEdge("Estadio", "Terminal", 11);
        g.addEdge("Terminal", "Parque", 6);
        return g;
    }

    public static void testDistanciaPortalAParque() {
        Grafo g = construirGrafoEjemplo();
        Grafo.ResultadoDijkstra res = g.dijkstra("Portal");

        int dist = res.distancias.get("Parque");
        if (dist != 32) {
            throw new AssertionError("Distancia Portal -> Parque incorrecta. Esperado: 32, Obtenido: " + dist);
        }

        List<String> camino = Grafo.reconstruirCamino(res.anterior, "Portal", "Parque");
        List<String> esperado = List.of("Portal", "Museo", "Estadio", "Terminal", "Parque");
        if (!esperado.equals(camino)) {
            throw new AssertionError("Camino Portal -> Parque incorrecto. Esperado: " + esperado + ", Obtenido: " + camino);
        }
        System.out.println("  ✅ testDistanciaPortalAParque: PASÓ");
    }

    public static void testDistanciaMuseoAUniversidad() {
        Grafo g = construirGrafoEjemplo();
        Grafo.ResultadoDijkstra res = g.dijkstra("Museo");

        int dist = res.distancias.get("Universidad");
        if (dist != 23) {
            throw new AssertionError("Distancia Museo -> Universidad incorrecta. Esperado: 23, Obtenido: " + dist);
        }

        List<String> camino = Grafo.reconstruirCamino(res.anterior, "Museo", "Universidad");
        List<String> esperado = List.of("Museo", "Calle26", "Centro", "Universidad");
        if (!esperado.equals(camino)) {
            throw new AssertionError("Camino Museo -> Universidad incorrecto. Esperado: " + esperado + ", Obtenido: " + camino);
        }
        System.out.println("  ✅ testDistanciaMuseoAUniversidad: PASÓ");
    }

    public static void testDistanciaOrigenIgualADestino() {
        Grafo g = construirGrafoEjemplo();
        Grafo.ResultadoDijkstra res = g.dijkstra("Centro");

        int dist = res.distancias.get("Centro");
        if (dist != 0) {
            throw new AssertionError("Distancia Centro -> Centro incorrecta. Esperado: 0, Obtenido: " + dist);
        }
        System.out.println("  ✅ testDistanciaOrigenIgualADestino: PASÓ");
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     PRUEBAS UNITARIAS: ALGORITMO DIJKSTRA");
        System.out.println("==========================================");

        testDistanciaPortalAParque();
        testDistanciaMuseoAUniversidad();
        testDistanciaOrigenIgualADestino();

        System.out.println("\nTodas las pruebas de Dijkstra se ejecutaron con éxito. ✅\n");
    }
}
