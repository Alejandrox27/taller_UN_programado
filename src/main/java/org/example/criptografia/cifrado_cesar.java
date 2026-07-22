package org.example.criptografia;

import java.util.ArrayList;
import java.util.List;

public class cifrado_cesar {
    // Punto 5.1.1 cifrado Cesar: Romper un mensaje antiguo

    public String descifrar_mensaje (String mensaje, int k) {
        StringBuilder mensaje_descifrado = new StringBuilder();

        for (char letra: mensaje.toCharArray()) {
            if (Character.isUpperCase(letra)) {
                // JAVA se pueden hacer operaciones con variables tipo char
                // para obtener la posicion ASCII de la letra, tomando referencia A
                // 'A' tiene la posicion 0
                int posicion = letra - 'A';
                /*
                La operación (posicion - k + 26)%26 sirve para restar el k a la posición
                de la letra. Sin embargo, es posible que de un valor negativo, por tanto
                se suma 26 y se complementa con el modulo 26 para que de la posición ASCII
                de la letra, puesto que el abecedario en mayúsculas debería ir en círculos de
                A a Z repitiéndose.
                */
                int nueva_posicion = (posicion - k + 26)%26;
                // por ultimo, simplemente es retornar ese valor numérico a tipo char
                char letra_descifrada = (char) (nueva_posicion + 'A');
                mensaje_descifrado.append(letra_descifrada);

            } else if (Character.isLowerCase(letra)) {
                // El proceso es similar a las mayúsculas, ya que son iguales solo que
                // en mayúsculas y minúsculas
                int posicion = letra - 'a';
                int nueva_posicion = (posicion - k + 26)%26;
                char letra_descifrada = (char) (nueva_posicion + 'a');
                mensaje_descifrado.append(letra_descifrada);

            } else {
                mensaje_descifrado.append(letra);
            }
        };

        return mensaje_descifrado.toString();
    };

    public List<String> descifrar_mensaje (String mensaje) {
        List<String> mensajes_descifrados = new ArrayList<>();

        for (int k = 0; k < 26; k++) {
            StringBuilder mensaje_descifrado = new StringBuilder();

            for (char letra: mensaje.toCharArray()) {
                if (Character.isUpperCase(letra)) {
                    int posicion = letra - 'A';

                    int nueva_posicion = (posicion - k + 26)%26;
                    char letra_descifrada = (char) (nueva_posicion + 'A');
                    mensaje_descifrado.append(letra_descifrada);

                } else if (Character.isLowerCase(letra)) {
                    int posicion = letra - 'a';
                    int nueva_posicion = (posicion - k + 26)%26;
                    char letra_descifrada = (char) (nueva_posicion + 'a');
                    mensaje_descifrado.append(letra_descifrada);

                } else {
                    mensaje_descifrado.append(letra);
                }
            }

            mensajes_descifrados.add(mensaje_descifrado.toString());
        }

        return mensajes_descifrados;

    };

    public String cifrar_mensaje (String mensaje, int k) {
        /*Este metodo es similar a descifrar mensaje, pero esta vez
        * no se resta k, sino que se suma*/
        StringBuilder mensaje_descifrado = new StringBuilder();

        for (char letra: mensaje.toCharArray()) {
            if (Character.isUpperCase(letra)) {
                // En este caso no es necesario sumar 26,
                // porque no habran numeros negativos. y por ejemplo el modulo de 26
                // usando 10 es el mismo que usando 36
                int posicion = letra - 'A';

                int nueva_posicion = (posicion + k)%26;
                char letra_descifrada = (char) (nueva_posicion + 'A');
                mensaje_descifrado.append(letra_descifrada);

            } else if (Character.isLowerCase(letra)) {
                int posicion = letra - 'a';
                int nueva_posicion = (posicion + k)%26;
                char letra_descifrada = (char) (nueva_posicion + 'a');
                mensaje_descifrado.append(letra_descifrada);

            } else {
                mensaje_descifrado.append(letra);
            }
        };

        return mensaje_descifrado.toString();
    };
}