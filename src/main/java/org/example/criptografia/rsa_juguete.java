package org.example.criptografia;

public class rsa_juguete {
    /*
    Un programa que reciba dos primos p, q y un exponente público
    e, y que calcule:
    * n = pq;
    * φ(n) = (p − 1)(q − 1);
    * el inverso modular d de e módulo φ(n);
    * el cifrado C ≡ M^e(mod n);
    * el descifrado M ≡ C^d(mod n).
    * */

    public void rsa(int p, int q, int e, int M) {
        // 1. Calcular n y φ(n)
        int n = p * q;
        int totiente_de_euler = (p - 1) * (q - 1);

        // 2. Validar que e sea coprimo con φ(n)
        if (gcd(e, totiente_de_euler) != 1) {
            throw new IllegalArgumentException(
                    "Error: El exponente e = " + e + " no es válido porque gcd(e, φ(n)) != 1"
            );
        }

        // 3. Calcular la clave privada d (Inverso Modular)
        int d = inversoModular(e, totiente_de_euler);

        // 4. Cifrado: C = (M^e) mod n
        int C = potenciacionModular(M, e, n);

        // 5. Descifrado: M_recuperado = (C^d) mod n
        int M_descifrado = potenciacionModular(C, d, n);

        // Impresión de Resultados
        System.out.println("==========================================");
        System.out.println("           RESULTADOS RSA JUGUETE         ");
        System.out.println("==========================================");
        System.out.println("Parámetros de entrada:");
        System.out.println("  - p = " + p + ", q = " + q + ", e = " + e + ", Mensaje M = " + M);
        System.out.println("\nCálculos:");
        System.out.println("  - n = " + n);                         // Esperado: 3233
        System.out.println("  - φ(n) = " + totiente_de_euler);       // Esperado: 3120
        System.out.println("  - Clave privada d = " + d);           // Esperado: 2753
        System.out.println("\nProceso RSA:");
        System.out.println("  - Criptograma C (Cifrado) = " + C);   // Esperado: 2790
        System.out.println("  - Mensaje M (Descifrado) = " + M_descifrado); // Esperado: 65
        System.out.println("==========================================");
    }

    /**
     * Calcula el inverso modular de 'a' módulo 'm' usando el Algoritmo de Euclides Extendido.
     * Retorna 'd' tal que (a * d) % m == 1
     */
    public int inversoModular(int a, int m) {
        int m0 = m;
        int y = 0, x = 1;

        if (m == 1) {
            return 0;
        }

        while (a > 1) {
            // q es el cociente entero de la división
            int q = a / m;
            int t = m;

            // m es el residuo (igual que en Euclides normal)
            m = a % m;
            a = t;
            t = y;

            // Actualizamos las variables auxiliares y, x
            y = x - q * y;
            x = t;
        }

        // Si x resulta ser negativo, le sumamos m0 para que quede en el rango positivo [0, m-1]
        if (x < 0) {
            x = x + m0;
        }

        return x;
    }
    public int gcd (int a, int b) {
        // si el residuo es 0 entonces el gcd es a
        if (b == 0) {
            return a;
        }
        /*
        Se usa la recursividad usando el algoritmo de Euclides
        el cual indica que se divide el divisor anterior por el residuo
        y el nuevo residuo se divide por el divisor anterior (el residuo anterior),
        perfecto uso de la recursividad.
        * */
        return gcd(b, a%b);
    };

    /**
     * Calcula (base^exponente) % modulo aplicando reducción modular en cada paso
     * para evitar el desbordamiento de enteros (Overflow).
     */
    public int potenciacionModular(int base, int exponente, int modulo) {
        long resultado = 1;
        long b = base % modulo;
        int exp = exponente;

        while (exp > 0) {
            // Si el exponente es impar, multiplicamos la base actual por el resultado
            if (exp % 2 == 1) {
                resultado = (resultado * b) % modulo;
            }
            // Elevamos la base al cuadrado y reducimos por el módulo
            b = (b * b) % modulo;
            // Dividimos el exponente entre 2
            exp = exp / 2;
        }
        return (int) resultado;
    }
}
