package org.example;

import org.example.criptografia.cifrado_cesar;
import org.example.criptografia.rsa_juguete;

public class Main {
    public static void main(String[] args) {

        // Primero crear un objeto de la clase
        /*cifrado_cesar cesar = new cifrado_cesar();

        String mensaje = cesar.descifrar_mensaje("KROD XQDO", 3);
        System.out.println(mensaje); // HOLA UNAL

        System.out.println(cesar.cifrar_mensaje("HOLA UNAL", 3));

        System.out.println(cesar.descifrar_mensaje("KROD XQDO"));*/

        rsa_juguete rsa_j = new rsa_juguete();

        rsa_j.rsa(61, 53, 17, 65);


    }
}