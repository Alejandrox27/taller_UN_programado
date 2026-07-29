package org.example;

import org.example.criptografia.cifrado_cesar;
import org.example.criptografia.rsa_juguete;
import org.example.criptografia.MPCBasico;
import org.example.grafos.CerrarEstacion;
import org.example.grafos.DijkstraDemo;
import org.example.boole.Tablas_de_verdad;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        cifrado_cesar cesar = new cifrado_cesar();
        rsa_juguete rsaJuguete = new rsa_juguete();
        Tablas_de_verdad algebra_boole = new Tablas_de_verdad();


        while (true) {
            System.out.println("==============================================");
            System.out.println("  TALLER TERCER CORTE - MATEMÁTICAS DISCRETAS  ");
            System.out.println("==============================================");
            System.out.println("1. Cifrado César (cifrado_cesar.java)");
            System.out.println("2. RSA de Juguete (rsa_juguete.java)");
            System.out.println("3. MPC Básico - Suma y Promedio (MPCBasico.java)");
            System.out.println("4. Algoritmo de Dijkstra (DijkstraDemo.java)");
            System.out.println("5. Análisis de Cerrar Estación (CerrarEstacion.java)");
            System.out.println("6. Ver tablas de verdad");

            System.out.println("0. Salir");
            System.out.print("Seleccione un ejercicio a ejecutar (1-6): ");

            String opcion = scanner.nextLine().trim();
            System.out.println();

            if (opcion.equals("1")) {
                System.out.println("=== Cifrado César ===");
                System.out.println("1. Cifrar texto");
                System.out.println("2. Descifrar texto");
                System.out.println("3. Fuerza bruta (26 opciones)");
                System.out.print("Seleccione una opción: ");
                String sub = scanner.nextLine().trim();
                if (sub.equals("1")) {
                    System.out.print("Texto a cifrar: ");
                    String txt = scanner.nextLine();
                    System.out.print("Desplazamiento (k): ");
                    int k = Integer.parseInt(scanner.nextLine().trim());
                    System.out.println("Resultado: " + cesar.cifrar_mensaje(txt, k));
                } else if (sub.equals("2")) {
                    System.out.print("Texto a descifrar: ");
                    String txt = scanner.nextLine();
                    System.out.print("Desplazamiento (k): ");
                    int k = Integer.parseInt(scanner.nextLine().trim());
                    System.out.println("Resultado: " + cesar.descifrar_mensaje(txt, k));
                } else if (sub.equals("3")) {
                    System.out.print("Texto a descifrar (fuerza bruta): ");
                    String txt = scanner.nextLine();
                    List<String> opcs = cesar.descifrar_mensaje(txt);
                    for (int i = 0; i < opcs.size(); i++) {
                        System.out.println("k=" + i + ": " + opcs.get(i));
                    }
                }
            } else if (opcion.equals("2")) {
                System.out.println("=== RSA de Juguete ===");
                System.out.print("Ingrese primo p (por defecto 61): ");
                String pStr = scanner.nextLine().trim();
                int p = pStr.isEmpty() ? 61 : Integer.parseInt(pStr);

                System.out.print("Ingrese primo q (por defecto 53): ");
                String qStr = scanner.nextLine().trim();
                int q = qStr.isEmpty() ? 53 : Integer.parseInt(qStr);

                System.out.print("Ingrese exponente e (por defecto 17): ");
                String eStr = scanner.nextLine().trim();
                int e = eStr.isEmpty() ? 17 : Integer.parseInt(eStr);

                System.out.print("Ingrese mensaje numérico M (por defecto 65): ");
                String mStr = scanner.nextLine().trim();
                int m = mStr.isEmpty() ? 65 : Integer.parseInt(mStr);

                try {
                    rsaJuguete.rsa(p, q, e, m);
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            } else if (opcion.equals("3")) {
                MPCBasico.menuPrincipal();
            } else if (opcion.equals("4")) {
                DijkstraDemo.main(new String[0]);
            } else if (opcion.equals("5")) {
                CerrarEstacion.main(new String[0]);
            } else if (opcion.equals("6")) {
                algebra_boole.resolver_expresion_exhaustiva();
            } else if (opcion.equals("0")) {
                System.out.println("¡Gracias por utilizar el sistema!");
                break;
            } else {
                System.out.println("Opción no válida. Intente nuevamente.\n");
            }
            System.out.println();
        }
    }
}