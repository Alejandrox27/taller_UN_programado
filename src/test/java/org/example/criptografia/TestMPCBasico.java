package org.example.criptografia;

import java.util.List;

public class TestMPCBasico {

    public static void testGenerarPartesSumanLaNotaOriginal() {
        int M = 1000003;
        int nota = 37;
        int[] partes = MPCBasico.generarPartes(nota, M);
        int s1 = partes[0], s2 = partes[1], s3 = partes[2];

        int suma = (s1 + s2 + s3) % M;
        if (suma != nota) {
            throw new AssertionError("La suma de partes debe ser igual a la nota original. Esperado: " + nota + ", Obtenido: " + suma);
        }
        System.out.println("  ✅ testGenerarPartesSumanLaNotaOriginal: PASÓ");
    }

    public static void testEjemploMinimoDelEnunciado() {
        List<Integer> notas = List.of(40, 35, 50, 25);
        MPCBasico.ResultadoSimulacion resultado = MPCBasico.simularProtocolo(notas);

        if (resultado.sumaTotal != 150) {
            throw new AssertionError("Suma total incorrecta. Esperado: 150, Obtenido: " + resultado.sumaTotal);
        }
        if (Math.abs(resultado.promedio - 37.5) > 0.0001) {
            throw new AssertionError("Promedio incorrecto. Esperado: 37.5, Obtenido: " + resultado.promedio);
        }
        System.out.println("  ✅ testEjemploMinimoDelEnunciado: PASÓ");
    }

    public static void testNingunServidorVeLaNotaOriginal() {
        int M = 1000003;
        int nota = 45;
        int[] partes = MPCBasico.generarPartes(nota, M);
        int s1 = partes[0], s2 = partes[1], s3 = partes[2];

        if (s1 == nota && s2 == nota && s3 == nota) {
            throw new AssertionError("Las partes individuales no deberían revelar directamente la nota.");
        }
        System.out.println("  ✅ testNingunServidorVeLaNotaOriginal: PASÓ");
    }

    public static void testPromedioSinNotasLanzaError() {
        try {
            MPCBasico.calcularPromedio(0, 0);
            throw new AssertionError("Se esperaba IllegalArgumentException al calcular promedio sin notas.");
        } catch (IllegalArgumentException ex) {
            System.out.println("  ✅ testPromedioSinNotasLanzaError: PASÓ");
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     PRUEBAS UNITARIAS: MPC BÁSICO");
        System.out.println("==========================================");

        testGenerarPartesSumanLaNotaOriginal();
        testEjemploMinimoDelEnunciado();
        testNingunServidorVeLaNotaOriginal();
        testPromedioSinNotasLanzaError();

        System.out.println("\nTodas las pruebas de MPC Básico se ejecutaron con éxito. ✅\n");
    }
}
