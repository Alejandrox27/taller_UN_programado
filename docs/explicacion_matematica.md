# Explicación Matemática de las Soluciones

Este documento presenta la fundamentación teórica y matemática rigurosa de cada una de las soluciones algorítmicas desarrolladas en el taller.

---

## 1. Criptografía

### 1.1 Cifrado César (`cifrado_cesar.java`)

El Cifrado César es una técnica de cifrado por sustitución monoalfabética basada en la **aritmética modular** sobre el anillo de residuos enteros $\mathbb{Z}_{26}$.

#### Representación Formal del Alfabeto
Se establece un isomorfismo entre el conjunto de letras mayúsculas del alfabeto castellano/inglés de 26 letras y el conjunto de enteros $\mathbb{Z}_{26} = \{0, 1, 2, \dots, 25\}$:
$$\text{'A'} \to 0, \quad \text{'B'} \to 1, \quad \dots, \quad \text{'Z'} \to 25$$

#### Función de Cifrado
Dado un carácter en claro codificado numéricamente como $P \in \mathbb{Z}_{26}$ y una clave secreta de desplazamiento $k \in \mathbb{Z}_{26}$, la función de cifrado $E(P, k)$ se define como:
$$E(P, k) = (P + k) \pmod{26}$$

#### Función de Descifrado
Para revertir el cifrado y recuperar el mensaje original a partir del criptograma $C \in \mathbb{Z}_{26}$:
$$D(C, k) = (C - k) \pmod{26}$$

*Ajuste de Implementación:* En lenguajes de programación como Java, el operador módulo `%` sobre un valor negativo puede arrojar un resultado negativo (ej. $-3 \pmod{26} = -3$). Para garantizar que el residuo pertenezca a $[0, 25]$, se aplica la propiedad de congruencia sumando $26$:
$$D(C, k) = (C - k + 26) \pmod{26}$$

#### Ataque por Fuerza Bruta (Búsqueda Exhaustiva de Clave)
Como la cardinalidad del espacio de claves es acotada $(|\mathcal{K}| = 26)$, la seguridad del sistema es $O(1)$. Un atacante genera el conjunto de decryptos posibles:
$$S = \{ D(C, k) \mid k \in [0, 25] \}$$
donde exactamente un $k$ produce el texto plano inteligible en lenguaje natural.

---

### 1.2 RSA de Juguete (`rsa_juguete.java`)

RSA (Rivest-Shamir-Adleman) es un criptosistema de clave pública basado en la dificultad computacional del **Problema de Factorización Entera** y el **Teorema de Euler**.

#### 1. Generación del Módulo y Totiente de Euler
Dados dos números primos distintos $p$ y $q$:
- Módulo RSA: 
  $$n = p \cdot q$$
- Función Totiente de Euler $\phi(n)$, que cuenta los enteros positivos menores a $n$ coprimos con $n$:
  $$\phi(n) = (p - 1)(q - 1)$$

#### 2. Selección del Exponente Público $e$ y Verificación con Euclides
El exponente público $e$ debe ser coprimo con $\phi(n)$:
$$\gcd(e, \phi(n)) = 1$$
El **Algoritmo de Euclides** encuentra el Máximo Común Divisor aplicando divisiones sucesivas:
$$r_0 = \phi(n), \quad r_1 = e, \quad r_{i-1} = q_i \cdot r_i + r_{i+1}$$
hasta obtener residuo $0$. Si $r_{\text{último}} = 1$, la clave $e$ es válida.

#### 3. Algoritmo de Euclides Extendido e Inverso Modular $d$
La clave privada $d$ es el inverso multiplicativo de $e$ módulo $\phi(n)$:
$$e \cdot d \equiv 1 \pmod{\phi(n)}$$
El Algoritmo de Euclides Extendido encuentra los coeficientes de Bézout $x, y \in \mathbb{Z}$ tales que:
$$e \cdot x + \phi(n) \cdot y = \gcd(e, \phi(n)) = 1$$
Tomando módulo $\phi(n)$ en ambos lados:
$$e \cdot x \equiv 1 \pmod{\phi(n)} \implies d \equiv x \pmod{\phi(n)}$$
Si $x < 0$, se normaliza calculando $d = x + \phi(n)$.

#### 4. Cifrado y Descifrado Modular
- **Cifrado:** $C \equiv M^e \pmod n$
- **Descifrado:** $M \equiv C^d \pmod n$

**Demostración de Correctitud por el Teorema de Euler:**
Como $e \cdot d \equiv 1 \pmod{\phi(n)}$, existe un entero $k$ tal que $e \cdot d = 1 + k \cdot \phi(n)$.
$$C^d \equiv (M^e)^d = M^{e \cdot d} = M^{1 + k \cdot \phi(n)} = M \cdot (M^{\phi(n)})^k \pmod n$$
Por el Teorema de Euler, $M^{\phi(n)} \equiv 1 \pmod n$ (para $\gcd(M, n) = 1$):
$$C^d \equiv M \cdot (1)^k \equiv M \pmod n$$

#### 5. Potenciación Modular Binaria
Para computar $base^{exp} \pmod{mod}$ sin desbordar los tipos numéricos enteros de 64 bits ($long$), se utiliza la representación binaria del exponente $exp = \sum b_i 2^i$:
$$a^b \pmod m = \prod_{i: b_i = 1} a^{2^i} \pmod m$$
reduciendo los cuadrados intermedios módulo $m$ en cada paso.

---

### 1.3 Computación Multipartita Segura - MPC Básico (`MPCBasico.java`)

El protocolo implementa un esquema de **Secreto Compartido Aditivo (Additive Secret Sharing)** sobre el cuerpo finito $\mathbb{Z}_M$ con $M = 1000003$.

#### 1. Fragmentación Secreta de los Datos (Secret Sharing)
Dada una nota secreta $x \in \mathbb{Z}_M$, el cliente genera tres fragmentos $s_1, s_2, s_3$ tal que:
1. $s_1 \xleftarrow{R} \mathbb{Z}_M$ (muestra aleatoria uniforme).
2. $s_2 \xleftarrow{R} \mathbb{Z}_M$ (muestra aleatoria uniforme).
3. $s_3 = (x - s_1 - s_2) \pmod M$.

**Seguridad de la Información (Information-Theoretic Security):**
Cualquier servidor individual $i \in \{1, 2, 3\}$ recibe únicamente $s_i$, el cual es estadísticamente independiente de la nota real $x$. Sin la cooperación de las 3 partes, la probabilidad condicional es uniforme: $P(x \mid s_i) = P(x) = \frac{1}{M}$.

#### 2. Homomorfismo Aditivo y Reconstrucción
Dada una colección de $N$ notas secretas $\{x^{(1)}, x^{(2)}, \dots, x^{(N)}\}$:
Cada servidor $j$ calcula la suma local de sus fragmentos:
$$S_j = \sum_{i=1}^N s_j^{(i)} \pmod M \quad \text{para } j \in \{1, 2, 3\}$$

Al reunir las sumas parciales $S_1, S_2, S_3$, la suma global total $S_{\text{total}}$ se reconstruye aplicando la propiedad asociativa y conmutativa de la adición modular:
$$S_{\text{total}} \equiv S_1 + S_2 + S_3 \equiv \sum_{i=1}^N (s_1^{(i)} + s_2^{(i)} + s_3^{(i)}) \equiv \sum_{i=1}^N x^{(i)} \pmod M$$

#### 3. Cálculo del Promedio
El promedio público $\bar{x}$ se obtiene dividiendo la suma total entre la cantidad de notas $N$:
$$\bar{x} = \frac{S_{\text{total}}}{N}$$

---

## 2. Teoría de Grafos

### 2.1 Representación de Grafos y Algoritmo de Dijkstra (`Grafo.java` / `DijkstraDemo.java`)

#### Modelo Matemático del Grafo Ponderado
Un sistema de transporte se representa como un grafo no dirigido ponderado $G = (V, E, w)$, donde:
- $V = \{v_1, v_2, \dots, v_n\}$ es el conjunto de vértices (estaciones).
- $E \subseteq \{\{u, v\} \mid u, v \in V, u \neq v\}$ es el conjunto de aristas no dirigidas (conexiones).
- $w: E \to \mathbb{R}^+$ es la función de costo/distancia no negativa asociando cada arista a su peso $w(u, v)$.

#### Algoritmo de Dijkstra
Dijkstra encuentra la ruta de costo mínimo desde un vértice origen $s \in V$ a todos los demás vértices.

1. **Inicialización:**
   $$d[s] = 0, \quad d[v] = \infty \quad \forall v \in V \setminus \{s\}, \quad \pi[v] = \text{NIL} \quad \forall v \in V$$
2. **Propiedad de Relajación (Relaxation):**
   Para cada arista $\{u, v\} \in E$, si el camino que pasa por $u$ mejora la distancia acumulada hacia $v$:
   $$\text{Si } d[u] + w(u, v) < d[v] \implies d[v] = d[u] + w(u, v), \quad \pi[v] = u$$
3. **Invariante de Extracción Rápida:**
   Utilizando una cola de prioridad basada en montículo binario (Min-Heap), el nodo no visitado con menor $d[u]$ se extrae en $O(\log |V|)$, logrando una complejidad global de:
   $$\mathcal{O}((|V| + |E|) \log |V|)$$

#### Reconstrucción del Camino Mínimo
Dada la función de predecesores $\pi: V \to V \cup \{\text{NIL}\}$, la secuencia única de vértices en el camino óptimo desde $s$ hasta $t$ se reconstruye de manera inversa:
$$\text{Camino}(s, t) = \langle s = v_0, v_1, \dots, v_k = t \rangle \quad \text{donde } v_{i-1} = \pi[v_i]$$

---

### 2.2 Análisis de Cierre de Estación / Subgrafos Inducidos (`CerrarEstacion.java`)

#### Eliminación de Vértices y Subgrafo Inducido
El cierre de una estación $v_c \in V$ produce un nuevo subgrafo inducido $G' = G[V \setminus \{v_c\}] = (V', E')$, donde:
- $V' = V \setminus \{v_c\}$
- $E' = \{ \{u, w\} \in E \mid u \neq v_c \land w \neq v_c \}$

#### Función de Impacto de Cierre
Para un par de estaciones origen-destino $(u, v)$ con $u, v \in V'$, la función de impacto $\Delta d(u, v)$ compara la distancia en el grafo modificado $d_{G'}(u, v)$ frente a la distancia original $d_G(u, v)$:

$$\Delta d(u, v) = \begin{cases} 
d_{G'}(u, v) - d_G(u, v) & \text{si } d_{G'}(u, v) < \infty \\
\infty & \text{si } d_{G'}(u, v) = \infty \text{ (Desconexión)}
\end{cases}$$

#### Clasificación Topológica del Impacto
1. **SIN CAMBIO ($\Delta d(u, v) = 0$):** El camino mínimo original $P_G(u, v)$ no contenía al vértice $v_c$.
2. **MÁS LARGO ($0 < \Delta d(u, v) < \infty$):** El camino original transitaba por $v_c$, pero existen rutas alternativas en $G'$.
3. **DESCONECTADO ($d_{G'}(u, v) = \infty$):** El vértice $v_c$ actuaba como un **Vértice de Corte (Cut Vertex)** o punto de articulación para el componente conexo que unía $u$ y $v$.
