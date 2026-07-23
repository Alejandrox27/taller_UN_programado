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

    public void rsa (int p, int q, int e) {
        int n = p*q;
        int totiente_de_euler = (p-1)*(q-1);

        // comprobar que e sea coprimo de φ(n) (Maximo comun divisor debe ser 1)
        if (gcd(e, totiente_de_euler) != 1) {
            throw new IllegalArgumentException(
                    "Error: El exponente e = " + e + " no es válido porque gcd(e, φ(n)) != 1. " +
                            "No es coprimo con φ(n) = " + totiente_de_euler
            );
        }

        /*el inverso modular d de e módulo φ(n)
        * ejemplo: usando los datos del taller (e = 17 y φ(n) = 3120)
        * buscamos un número d que al multiplicarse por 17 y dividirse por 3120, el residuo sea 1.
        * */
        int d = inversoModular(e, totiente_de_euler);
    };

    public int inversoModular(int a, int m) {
        return 0;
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
}
