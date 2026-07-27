package org.example.criptografia;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class MPCBasico {
    public static final int MODULO_POR_DEFECTO = 1000003;
    private static final Random random = new Random();

    public static int[] generarPartes(int nota, int M) {
        int s1 = random.nextInt(M);
        int s2 = random.nextInt(M);
        int s3 = (nota - s1 - s2) % M;
        if (s3 < 0) {
            s3 += M;
        }
        return new int[]{s1, s2, s3};
    }

    public static int[] generarPartes(int nota) {
        return generarPartes(nota, MODULO_POR_DEFECTO);
    }

    public static class RepartoNotas {
        public final List<Integer> partesServidor1;
        public final List<Integer> partesServidor2;
        public final List<Integer> partesServidor3;

        public RepartoNotas(List<Integer> p1, List<Integer> p2, List<Integer> p3) {
            this.partesServidor1 = p1;
            this.partesServidor2 = p2;
            this.partesServidor3 = p3;
        }
    }

    public static RepartoNotas repartirNotas(List<Integer> notas, int M) {
        List<Integer> p1 = new ArrayList<>();
        List<Integer> p2 = new ArrayList<>();
        List<Integer> p3 = new ArrayList<>();

        for (int nota : notas) {
            int[] partes = generarPartes(nota, M);
            p1.add(partes[0]);
            p2.add(partes[1]);
            p3.add(partes[2]);
        }
        return new RepartoNotas(p1, p2, p3);
    }

    public static RepartoNotas repartirNotas(List<Integer> notas) {
        return repartirNotas(notas, MODULO_POR_DEFECTO);
    }

    public static int sumaParcialServidor(List<Integer> partesDeUnServidor, int M) {
        long suma = 0;
        for (int p : partesDeUnServidor) {
            suma += p;
        }
        int res = (int) (suma % M);
        if (res < 0) res += M;
        return res;
    }

    public static int sumaParcialServidor(List<Integer> partesDeUnServidor) {
        return sumaParcialServidor(partesDeUnServidor, MODULO_POR_DEFECTO);
    }

    public static int reconstruirSuma(int suma1, int suma2, int suma3, int M) {
        long sumaTotal = (long) suma1 + suma2 + suma3;
        int res = (int) (sumaTotal % M);
        if (res < 0) res += M;
        return res;
    }

    public static int reconstruirSuma(int suma1, int suma2, int suma3) {
        return reconstruirSuma(suma1, suma2, suma3, MODULO_POR_DEFECTO);
    }

    public static double calcularPromedio(int sumaTotal, int cantidadNotas) {
        if (cantidadNotas == 0) {
            throw new IllegalArgumentException("No hay notas para calcular el promedio.");
        }
        return (double) sumaTotal / cantidadNotas;
    }

    public static class ResultadoSimulacion {
        public final List<Integer> partesServidor1;
        public final List<Integer> partesServidor2;
        public final List<Integer> partesServidor3;
        public final int sumaServidor1;
        public final int sumaServidor2;
        public final int sumaServidor3;
        public final int sumaTotal;
        public final double promedio;

        public ResultadoSimulacion(List<Integer> p1, List<Integer> p2, List<Integer> p3,
                                   int s1, int s2, int s3, int sumaTotal, double promedio) {
            this.partesServidor1 = p1;
            this.partesServidor2 = p2;
            this.partesServidor3 = p3;
            this.sumaServidor1 = s1;
            this.sumaServidor2 = s2;
            this.sumaServidor3 = s3;
            this.sumaTotal = sumaTotal;
            this.promedio = promedio;
        }
    }

    public static ResultadoSimulacion simularProtocolo(List<Integer> notas, int M) {
        RepartoNotas reparto = repartirNotas(notas, M);
        int suma1 = sumaParcialServidor(reparto.partesServidor1, M);
        int suma2 = sumaParcialServidor(reparto.partesServidor2, M);
        int suma3 = sumaParcialServidor(reparto.partesServidor3, M);
        int sumaTotal = reconstruirSuma(suma1, suma2, suma3, M);
        double promedio = calcularPromedio(sumaTotal, notas.size());

        return new ResultadoSimulacion(
            reparto.partesServidor1, reparto.partesServidor2, reparto.partesServidor3,
            suma1, suma2, suma3, sumaTotal, promedio
        );
    }

    public static ResultadoSimulacion simularProtocolo(List<Integer> notas) {
        return simularProtocolo(notas, MODULO_POR_DEFECTO);
    }

    public static void menuPrincipal() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- MPC básico: suma y promedio sin revelar datos ---");
            System.out.println("1. Simular protocolo con una lista de notas");
            System.out.println("2. Salir");
            System.out.print("Elige una opción (1-2): ");
            String opcion = scanner.nextLine().trim();

            if (opcion.equals("1")) {
                System.out.print("Ingresa las notas separadas por coma (ej: 40,35,50,25): ");
                String texto = scanner.nextLine();
                try {
                    String[] tokens = texto.split(",");
                    List<Integer> notas = new ArrayList<>();
                    for (String t : tokens) {
                        notas.add(Integer.parseInt(t.trim()));
                    }
                    ResultadoSimulacion res = simularProtocolo(notas);
                    System.out.println("\nPartes que recibió el servidor 1: " + res.partesServidor1);
                    System.out.println("Partes que recibió el servidor 2: " + res.partesServidor2);
                    System.out.println("Partes que recibió el servidor 3: " + res.partesServidor3);
                    System.out.println("\nSuma parcial del servidor 1: " + res.sumaServidor1);
                    System.out.println("Suma parcial del servidor 2: " + res.sumaServidor2);
                    System.out.println("Suma parcial del servidor 3: " + res.sumaServidor3);
                    System.out.println("\nSuma total reconstruida: " + res.sumaTotal);
                    System.out.println("Promedio: " + res.promedio);
                } catch (Exception error) {
                    System.out.println("Entrada inválida. Usa solo números separados por coma.");
                }
            } else if (opcion.equals("2")) {
                System.out.println("Hasta luego.");
                break;
            } else {
                System.out.println("Opción no válida, intenta de nuevo.");
            }
        }
    }

    public static void main(String[] args) {
        menuPrincipal();
    }
}
