package org.example.grafos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Grafo {

    public static class Arista {
        public final String destino;
        public final int peso;

        public Arista(String destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    public final Map<String, List<Arista>> vertices;

    public Grafo() {
        this.vertices = new HashMap<>();
    }

    public void addEdge(String origen, String destino, int peso) {
        vertices.putIfAbsent(origen, new ArrayList<>());
        vertices.putIfAbsent(destino, new ArrayList<>());

        vertices.get(origen).add(new Arista(destino, peso));
        vertices.get(destino).add(new Arista(origen, peso));
    }

    public static class ElementoCola implements Comparable<ElementoCola> {
        public final int distancia;
        public final String nodo;

        public ElementoCola(int distancia, String nodo) {
            this.distancia = distancia;
            this.nodo = nodo;
        }

        @Override
        public int compareTo(ElementoCola otro) {
            return Integer.compare(this.distancia, otro.distancia);
        }
    }

    public static class ResultadoDijkstra {
        public final Map<String, Integer> distancias;
        public final Map<String, String> anterior;

        public ResultadoDijkstra(Map<String, Integer> distancias, Map<String, String> anterior) {
            this.distancias = distancias;
            this.anterior = anterior;
        }
    }

    public ResultadoDijkstra dijkstra(String origen) {
        Map<String, Integer> distancias = new HashMap<>();
        Map<String, String> anterior = new HashMap<>();
        Set<String> visitados = new HashSet<>();

        for (String v : vertices.keySet()) {
            distancias.put(v, Integer.MAX_VALUE);
            anterior.put(v, null);
        }
        distancias.put(origen, 0);

        PriorityQueue<ElementoCola> cola = new PriorityQueue<>();
        cola.add(new ElementoCola(0, origen));

        while (!cola.isEmpty()) {
            ElementoCola actualElem = cola.poll();
            int distActual = actualElem.distancia;
            String actual = actualElem.nodo;

            if (visitados.contains(actual)) {
                continue;
            }
            visitados.add(actual);

            List<Arista> vecinos = vertices.getOrDefault(actual, Collections.emptyList());
            for (Arista arista : vecinos) {
                String vecino = arista.destino;
                int peso = arista.peso;
                int nuevaDist = distActual + peso;

                if (nuevaDist < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDist);
                    anterior.put(vecino, actual);
                    cola.add(new ElementoCola(nuevaDist, vecino));
                }
            }
        }

        return new ResultadoDijkstra(distancias, anterior);
    }

    public static List<String> reconstruirCamino(Map<String, String> anterior, String origen, String destino) {
        List<String> camino = new ArrayList<>();
        camino.add(destino);
        String actual = destino;

        while (!actual.equals(origen)) {
            actual = anterior.get(actual);
            if (actual == null) {
                return null;
            }
            camino.add(actual);
        }

        Collections.reverse(camino);
        return camino;
    }
}
