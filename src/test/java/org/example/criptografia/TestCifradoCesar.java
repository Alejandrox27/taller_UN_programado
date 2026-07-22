package org.example.criptografia;

import java.util.List;

/**
 * Clase de prueba unitaria para verificar las funciones de cifrado y descifrado César.
 */
public class TestCifradoCesar {

    public static void main(String[] args) {
        cifrado_cesar cesar = new cifrado_cesar();
        int pruebasExitosas = 0;
        int totalPruebas = 3;

        System.out.println("==========================================");
        System.out.println("   PRUEBAS UNITARIAS: CIFRADO CÉSAR");
        System.out.println("==========================================\n");

        // Prueba 1: Cifrar mensaje
        String original = "HOLA MUNDO";
        int desplazar = 3;
        String cifradoEsperado = "KROD PXQGR";
        String cifradoObtenido = cesar.cifrar_mensaje(original, desplazar);

        System.out.println("[PRUEBA 1] Cifrar mensaje:");
        System.out.println("  - Entrada: '" + original + "', k=" + desplazar);
        System.out.println("  - Esperado: '" + cifradoEsperado + "'");
        System.out.println("  - Obtenido: '" + cifradoObtenido + "'");
        if (cifradoEsperado.equals(cifradoObtenido)) {
            System.out.println("  -> RESULTADO: PASÓ ✅\n");
            pruebasExitosas++;
        } else {
            System.out.println("  -> RESULTADO: FALLÓ ❌\n");
        }

        // Prueba 2: Descifrar mensaje con clave conocida
        String descifradoEsperado = original;
        String descifradoObtenido = cesar.descifrar_mensaje(cifradoObtenido, desplazar);

        System.out.println("[PRUEBA 2] Descifrar mensaje con k conocida:");
        System.out.println("  - Entrada: '" + cifradoObtenido + "', k=" + desplazar);
        System.out.println("  - Esperado: '" + descifradoEsperado + "'");
        System.out.println("  - Obtenido: '" + descifradoObtenido + "'");
        if (descifradoEsperado.equals(descifradoObtenido)) {
            System.out.println("  -> RESULTADO: PASÓ ✅\n");
            pruebasExitosas++;
        } else {
            System.out.println("  -> RESULTADO: FALLÓ ❌\n");
        }

        // Prueba 3: Descifrar mensaje por fuerza bruta
        List<String> opciones = cesar.descifrar_mensaje(cifradoObtenido);
        System.out.println("[PRUEBA 3] Fuerza Bruta (26 posibilidades):");
        System.out.println("  - Total generados: " + opciones.size());
        boolean encontrado = opciones.contains(original);
        if (encontrado && opciones.size() == 26) {
            System.out.println("  - El mensaje original fue encontrado en la clave k=" + desplazar);
            System.out.println("  -> RESULTADO: PASÓ ✅\n");
            pruebasExitosas++;
        } else {
            System.out.println("  -> RESULTADO: FALLÓ ❌\n");
        }

        System.out.println("==========================================");
        System.out.println("RESUMEN: " + pruebasExitosas + "/" + totalPruebas + " pruebas pasadas.");
        System.out.println("==========================================");
    }
}
