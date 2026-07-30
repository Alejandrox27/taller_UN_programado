package org.example;

import org.example.boole.ShannonAlgoritmo;
import org.example.criptografia.cifrado_cesar;
import org.example.criptografia.rsa_juguete;
import org.example.criptografia.MPCBasico;
import org.example.grafos.CerrarEstacion;
import org.example.grafos.DijkstraDemo;
import org.example.boole.Tablas_de_verdad;
import org.example.boole.QuineMcCluskey;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Menú añadido para que el usuario pueda probar a su gusto cada tema
        Scanner scanner = new Scanner(System.in);
        cifrado_cesar cesar = new cifrado_cesar();
        rsa_juguete rsaJuguete = new rsa_juguete();
        Tablas_de_verdad algebra_boole = new Tablas_de_verdad();
        ShannonAlgoritmo shannon = new ShannonAlgoritmo();

        while (true) {
            System.out.println("==============================================");
            System.out.println("  TALLER TERCER CORTE - MATEMATICAS DISCRETAS  ");
            System.out.println("==============================================");
            System.out.println("1. Cifrado Cesar (cifrado_cesar.java)");
            System.out.println("2. RSA de Juguete (rsa_juguete.java)");
            System.out.println("3. MPC Basico - Suma y Promedio (MPCBasico.java)");
            System.out.println("4. Algoritmo de Dijkstra (DijkstraDemo.java)");
            System.out.println("5. Analisis de Cerrar Estacion (CerrarEstacion.java)");
            System.out.println("6. Ver tablas de verdad (Tablas_de_verdad.java)");
            System.out.println("7. Algoritmo de Quine-McCluskey (QuineMcCluskey.java)");
            System.out.println("8. Algoritmo de Shannon (ShannonAlgoritmo.java)");
            System.out.println("0. Salir");
            System.out.print("Seleccione un ejercicio a ejecutar (0-8): ");

            // elige una opción entre las disponibles
            String opcion = scanner.nextLine().trim();
            System.out.println();


            //dependiendo de la opción se ejecuta alguno de los temas
            if (opcion.equals("1")) {
                System.out.println("=== Cifrado Cesar ===");
                System.out.println("1. Cifrar texto");
                System.out.println("2. Descifrar texto");
                System.out.println("3. Fuerza bruta (26 opciones)");
                System.out.print("Seleccione una opcion: ");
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

                System.out.print("Ingrese mensaje numerico M (por defecto 65): ");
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
                algebra_boole.menu();
            } else if (opcion.equals("7")) {
                System.out.println("=== Algoritmo de Quine-McCluskey ===");
                System.out.println("1. Ejecutar casos de demostracion predefinidos");
                System.out.println("2. Ingresar minterminos personalizados");
                System.out.print("Seleccione una opcion (1-2): ");
                String subQM = scanner.nextLine().trim();
                if (subQM.equals("1")) {
                    QuineMcCluskey.main(new String[0]);
                } else if (subQM.equals("2")) {
                    try {
                        System.out.print("Ingrese el numero de variables (ej. 3 o 4): ");
                        int numVars = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Ingrese los minterminos separados por comas (ej. 1, 3, 5, 7): ");
                        String minInput = scanner.nextLine().trim();
                        String[] tokens = minInput.split(",");
                        Set<Integer> minset = new HashSet<>();
                        for (String t : tokens) {
                            if (!t.trim().isEmpty()) {
                                minset.add(Integer.parseInt(t.trim()));
                            }
                        }

                        List<String> nombresVars = Arrays.asList("A", "B", "C", "D", "E", "F").subList(0, numVars);
                        QuineMcCluskey.mostrarCaso(minset, numVars, nombresVars);
                    } catch (Exception ex) {
                        System.out.println("Error en la entrada: " + ex.getMessage());
                    }
                }
            } else if (opcion.equals("8")) {
                System.out.println("=== Algoritmo de Shannon (Entropia) ===");
                System.out.println("1. Analizar un texto");
                System.out.println("2. Comparar dos textos");
                System.out.print("Seleccione una opcion (1-2): ");
                String subShannon = scanner.nextLine().trim();

                if (subShannon.equals("1")) {
                    System.out.println("Ingrese el texto que quiera analizar:");
                    System.out.print(">> ");
                    String texto = scanner.nextLine();
                    shannon.algoritmoShannon(texto);
                } else if (subShannon.equals("2")) {
                    System.out.println("Ingrese el primer texto:");
                    System.out.print(">> ");
                    String texto1 = scanner.nextLine();

                    System.out.println("Ingrese el segundo texto:");
                    System.out.print(">> ");
                    String texto2 = scanner.nextLine();

                    shannon.comparacionTextos(texto1, texto2);
                } else {
                    System.out.println("Opcion no valida.");
                }
            } else if (opcion.equals("0")) {
                System.out.println("Gracias por utilizar el sistema!");
                break;
            } else {
                System.out.println("Opcion no valida. Intente nuevamente.\n");
            }
            System.out.println();
        }
    }
}