# Explicación Matemática de las Soluciones

Este documento contiene la fundamentación matemática de los algoritmos implementados en el taller.

---

## 1. Criptografía

### 1.1 Cifrado César (Punto 5.1.1)

El Cifrado César es una técnica de cifrado por sustitución monoaflfabética basada en la aritmética modular sobre el conjunto de residuos enteros modulo \(Z_n\), donde para el alfabeto latino estándar sin 'ñ', \(n = 26\).

#### Representación Matemática del Alfabeto
Cada carácter se mapea a un entero en el rango \(\{0, 1, \dots, 25\}\):
\[
\text{'A'} \to 0, \quad \text{'B'} \to 1, \quad \dots, \quad \text{'Z'} \to 25
\]

#### Función de Cifrado
Dado un carácter en la posición \(P\) y una clave de desplazamiento \(k \in \{0, 1, \dots, 25\}\), la función de cifrado \(E(P, k)\) se define formalmente como:
\[
E(P, k) = (P + k) \pmod{26}
\]

#### Función de Descifrado (Clave Conocida)
Para recuperar el texto claro a partir de un carácter cifrado \(C\):
\[
D(C, k) = (C - k) \pmod{26}
\]
*Nota de implementación:* En programación, dado que el operador módulo `%` sobre un entero negativo puede retornar un resultado negativo en algunos lenguajes como Java (ej. \(-3 \pmod{26} = -3\)), la fórmula se ajusta sumando el módulo 26 antes de aplicar la operación modular:
\[
D(C, k) = (C - k + 26) \pmod{26}
\]

#### Ataque por Fuerza Bruta (Ataque de Clave Exhaustiva)
Debido a que el espacio de claves \(\mathcal{K}\) es finito y de tamaño reducido (\(|\mathcal{K}| = 26\)), un atacante puede descifrar el criptograma probando iterativamente todos los posibles valores de \(k \in [0, 25]\):
\[
S = \{ D(C, k) \mid k = 0, 1, 2, \dots, 25 \}
\]
Esto genera una lista de 26 posibles mensajes, entre los cuales el usuario puede identificar visualmente o mediante análisis de frecuencias el mensaje legible en lenguaje natural.

---

## 2. Teoría de Grafos

### 2.1 Representación de Grafos
*(Espacio para la explicación matemática: Matriz de adyacencia \(A \in \mathbb{R}^{n \times n}\), lista de adyacencia, recorridos BFS/DFS, o algoritmo de Dijkstra).*

---

## 3. Álgebra de Boole

### 3.1 Expresiones y Tablas de Verdad
*(Espacio para la explicación matemática: Funciones booleanas \(f: \{0,1\}^n \to \{0,1\}\), formas normales disyuntivas (FND), simplificación mediante mapas de Karnaugh o leyes de De Morgan).*

---

## 4. Computación Cuántica

### 4.1 Estados y Puertas Cuánticas
*(Espacio para la explicación matemática: Qubits como vectores en el espacio de Hilbert \(\mathcal{H} = \mathbb{C}^2\), \(|\psi\rangle = \alpha|0\rangle + \beta|1\rangle\) con \(|\alpha|^2 + |\beta|^2 = 1\), y matrices unitarias para puertas cuánticas como Pauli-X, Hadamard \(H\)).*
