package org.example.grafos;

import java.util.List;

public class DijkstraDemo {

    public static void main(String[] args) {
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

        String origen = "Museo";
        String destino = "Universidad";

        Grafo.ResultadoDijkstra res = g.dijkstra(origen);
        List<String> camino = Grafo.reconstruirCamino(res.anterior, origen, destino);

        System.out.println("Distancia más corta de " + origen + " a " + destino + ": " + res.distancias.get(destino));
        System.out.println("Camino: " + String.join(" -> ", camino));
    }
}
