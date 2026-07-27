package org.example.criptografia;

public class TestRsaJuguete {

    public static void testGcdAlgoritmoEuclides() {
        rsa_juguete rsa = new rsa_juguete();
        int mcd = rsa.gcd(3120, 17);
        if (mcd != 1) {
            throw new AssertionError("El MCD de 3120 y 17 debe ser 1. Obtenido: " + mcd);
        }
        System.out.println("  ✅ testGcdAlgoritmoEuclides: PASÓ");
    }

    public static void testInversoModular() {
        rsa_juguete rsa = new rsa_juguete();
        int d = rsa.inversoModular(17, 3120);
        if (d != 2753) {
            throw new AssertionError("El inverso modular de e=17 mod 3120 debe ser 2753. Obtenido: " + d);
        }
        System.out.println("  ✅ testInversoModular: PASÓ");
    }

    public static void testPotenciacionModularCifradoYDescifrado() {
        rsa_juguete rsa = new rsa_juguete();
        int p = 61, q = 53, n = p * q; // 3233
        int e = 17, d = 2753, M = 65;

        // Cifrado: C = (M^e) mod n
        int C = rsa.potenciacionModular(M, e, n);
        if (C != 2790) {
            throw new AssertionError("El cifrado de M=65 debe ser C=2790. Obtenido: " + C);
        }

        // Descifrado: M = (C^d) mod n
        int M_descifrado = rsa.potenciacionModular(C, d, n);
        if (M_descifrado != 65) {
            throw new AssertionError("El descifrado de C=2790 debe regresar M=65. Obtenido: " + M_descifrado);
        }
        System.out.println("  ✅ testPotenciacionModularCifradoYDescifrado: PASÓ");
    }

    public static void testMetodoCompletoRsa() {
        rsa_juguete rsa = new rsa_juguete();
        // Ejecución del método rsa completo para la salida por consola
        rsa.rsa(61, 53, 17, 65);
        System.out.println("  ✅ testMetodoCompletoRsa: PASÓ");
    }

    public static void testExponenteInvalidoExcepcion() {
        rsa_juguete rsa = new rsa_juguete();
        try {
            rsa.rsa(61, 53, 18, 65); // 18 no es coprimo con 3120
            throw new AssertionError("Se esperaba IllegalArgumentException para e=18");
        } catch (IllegalArgumentException ex) {
            System.out.println("  ✅ testExponenteInvalidoExcepcion: PASÓ");
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     PRUEBAS UNITARIAS: RSA_JUGUETE");
        System.out.println("==========================================");

        testGcdAlgoritmoEuclides();
        testInversoModular();
        testPotenciacionModularCifradoYDescifrado();
        testMetodoCompletoRsa();
        testExponenteInvalidoExcepcion();

        System.out.println("\nTodas las pruebas de rsa_juguete se ejecutaron con éxito. ✅\n");
    }
}
