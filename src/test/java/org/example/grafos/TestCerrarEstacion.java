package org.example.grafos;

import java.util.List;

public class TestCerrarEstacion {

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

    public static void testCierreCentroImpactoVariado() {
        Grafo g = construirGrafoEjemplo();
        Grafo gCerrado = CerrarEstacion.eliminarVertice(g, "Centro");

        List<CerrarEstacion.ParOrigenDestino> pares = List.of(
            new CerrarEstacion.ParOrigenDestino("Portal", "Parque"),
            new CerrarEstacion.ParOrigenDestino("Museo", "Universidad"),
            new CerrarEstacion.ParOrigenDestino("Portal", "Universidad"),
            new CerrarEstacion.ParOrigenDestino("Estadio", "Universidad"),
            new CerrarEstacion.ParOrigenDestino("Calle26", "Terminal")
        );

        List<CerrarEstacion.ResultadoImpacto> resultados = CerrarEstacion.compararImpacto(g, gCerrado, pares);

        if (!"SIN CAMBIO".equals(resultados.get(0).estado)) {
            throw new AssertionError("Resultado [0] estado incorrecto: " + resultados.get(0).estado);
        }
        if (!Integer.valueOf(5).equals(resultados.get(1).diferencia)) {
            throw new AssertionError("Resultado [1] diferencia incorrecta: " + resultados.get(1).diferencia);
        }
        if (!Integer.valueOf(5).equals(resultados.get(2).diferencia)) {
            throw new AssertionError("Resultado [2] diferencia incorrecta: " + resultados.get(2).diferencia);
        }
        if (!Integer.valueOf(11).equals(resultados.get(3).diferencia)) {
            throw new AssertionError("Resultado [3] diferencia incorrecta: " + resultados.get(3).diferencia);
        }
        if (!Integer.valueOf(8).equals(resultados.get(4).diferencia)) {
            throw new AssertionError("Resultado [4] diferencia incorrecta: " + resultados.get(4).diferencia);
        }
        System.out.println("  ✅ testCierreCentroImpactoVariado: PASÓ");
    }

    public static void testCierrePortalSinImpacto() {
        Grafo g = construirGrafoEjemplo();
        Grafo gCerrado = CerrarEstacion.eliminarVertice(g, "Portal");

        List<CerrarEstacion.ParOrigenDestino> pares = List.of(
            new CerrarEstacion.ParOrigenDestino("Museo", "Parque"),
            new CerrarEstacion.ParOrigenDestino("Calle26", "Terminal"),
            new CerrarEstacion.ParOrigenDestino("Museo", "Terminal"),
            new CerrarEstacion.ParOrigenDestino("Estadio", "Parque"),
            new CerrarEstacion.ParOrigenDestino("Centro", "Universidad")
        );

        List<CerrarEstacion.ResultadoImpacto> resultados = CerrarEstacion.compararImpacto(g, gCerrado, pares);

        for (CerrarEstacion.ResultadoImpacto r : resultados) {
            if (!"SIN CAMBIO".equals(r.estado)) {
                throw new AssertionError("Se esperaba SIN CAMBIO pero fue: " + r.estado + " para " + r.origen + " -> " + r.destino);
            }
        }
        System.out.println("  ✅ testCierrePortalSinImpacto: PASÓ");
    }

    public static void testCierreProvocaDesconexion() {
        Grafo g = new Grafo();
        g.addEdge("A", "B", 2);
        g.addEdge("B", "C", 3);
        g.addEdge("C", "D", 4);
        g.addEdge("D", "E", 1);

        Grafo gCerrado = CerrarEstacion.eliminarVertice(g, "C");

        List<CerrarEstacion.ParOrigenDestino> pares = List.of(
            new CerrarEstacion.ParOrigenDestino("A", "E"),
            new CerrarEstacion.ParOrigenDestino("B", "D"),
            new CerrarEstacion.ParOrigenDestino("A", "B")
        );

        List<CerrarEstacion.ResultadoImpacto> resultados = CerrarEstacion.compararImpacto(g, gCerrado, pares);

        if (!"DESCONECTADO".equals(resultados.get(0).estado)) {
            throw new AssertionError("Resultado [0] debía ser DESCONECTADO");
        }
        if (!"DESCONECTADO".equals(resultados.get(1).estado)) {
            throw new AssertionError("Resultado [1] debía ser DESCONECTADO");
        }
        if (!"SIN CAMBIO".equals(resultados.get(2).estado)) {
            throw new AssertionError("Resultado [2] debía ser SIN CAMBIO");
        }
        System.out.println("  ✅ testCierreProvocaDesconexion: PASÓ");
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("    PRUEBAS UNITARIAS: CERRAR ESTACIÓN");
        System.out.println("==========================================");

        testCierreCentroImpactoVariado();
        testCierrePortalSinImpacto();
        testCierreProvocaDesconexion();

        System.out.println("\nTodas las pruebas de Cerrar Estación se ejecutaron con éxito. ✅\n");
    }
}
