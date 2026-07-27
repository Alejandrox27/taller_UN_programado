package org.example.grafos;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CerrarEstacion {

    public static Grafo eliminarVertice(Grafo g, String verticeACerrar) {
        Grafo nuevoGrafo = new Grafo();

        for (Map.Entry<String, List<Grafo.Arista>> entry : g.vertices.entrySet()) {
            String v = entry.getKey();
            if (v.equals(verticeACerrar)) {
                continue;
            }
            for (Grafo.Arista arista : entry.getValue()) {
                if (!arista.destino.equals(verticeACerrar)) {
                    nuevoGrafo.addEdge(v, arista.destino, arista.peso);
                }
            }
        }
        return nuevoGrafo;
    }

    public static class ParOrigenDestino {
        public final String origen;
        public final String destino;

        public ParOrigenDestino(String origen, String destino) {
            this.origen = origen;
            this.destino = destino;
        }
    }

    public static class ResultadoImpacto {
        public final String origen;
        public final String destino;
        public final int antes;
        public final Object despues; // Integer o "N/A"
        public final Integer diferencia; // null si DESCONECTADO
        public final String estado;

        public ResultadoImpacto(String origen, String destino, int antes, Object despues, Integer diferencia, String estado) {
            this.origen = origen;
            this.destino = destino;
            this.antes = antes;
            this.despues = despues;
            this.diferencia = diferencia;
            this.estado = estado;
        }
    }

    public static List<ResultadoImpacto> compararImpacto(Grafo gOriginal, Grafo gCerrado, List<ParOrigenDestino> pares) {
        List<ResultadoImpacto> resultados = new ArrayList<>();

        for (ParOrigenDestino par : pares) {
            String origen = par.origen;
            String destino = par.destino;

            Grafo.ResultadoDijkstra resAntes = gOriginal.dijkstra(origen);
            int distanciaAntes = resAntes.distancias.getOrDefault(destino, Integer.MAX_VALUE);

            Grafo.ResultadoDijkstra resDespues = gCerrado.dijkstra(origen);
            int distanciaDespues = resDespues.distancias.getOrDefault(destino, Integer.MAX_VALUE);

            String estado;
            Integer diferencia;
            Object despuesObj;

            if (distanciaDespues == Integer.MAX_VALUE) {
                estado = "DESCONECTADO";
                diferencia = null;
                despuesObj = "N/A";
            } else if (distanciaDespues > distanciaAntes) {
                estado = "MÁS LARGO";
                diferencia = distanciaDespues - distanciaAntes;
                despuesObj = distanciaDespues;
            } else {
                estado = "SIN CAMBIO";
                diferencia = 0;
                despuesObj = distanciaDespues;
            }

            resultados.add(new ResultadoImpacto(origen, destino, distanciaAntes, despuesObj, diferencia, estado));
        }

        return resultados;
    }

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

        String verticeCerrado = "Centro";
        Grafo gCerrado = eliminarVertice(g, verticeCerrado);

        List<ParOrigenDestino> pares = List.of(
            new ParOrigenDestino("Portal", "Parque"),
            new ParOrigenDestino("Museo", "Universidad"),
            new ParOrigenDestino("Portal", "Universidad"),
            new ParOrigenDestino("Estadio", "Universidad"),
            new ParOrigenDestino("Calle26", "Terminal")
        );

        List<ResultadoImpacto> resultados = compararImpacto(g, gCerrado, pares);

        System.out.println("Estación cerrada: " + verticeCerrado + "\n");
        System.out.printf("%-12s%-12s%-8s%-10s%-12s%s%n", "Origen", "Destino", "Antes", "Después", "Diferencia", "Estado");
        for (ResultadoImpacto r : resultados) {
            String difStr = (r.diferencia != null) ? String.valueOf(r.diferencia) : "None";
            System.out.printf("%-12s%-12s%-8d%-10s%-12s%s%n",
                r.origen, r.destino, r.antes, String.valueOf(r.despues), difStr, r.estado);
        }
    }
}
