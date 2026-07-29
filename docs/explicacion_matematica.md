# Explicacion Matematica de las Soluciones

Este documento presenta la fundamentacion teorica y matematica rigurosa de cada una de las soluciones algoritmicas desarrolladas en el taller.

---

## 1. Criptografia

### 1.1 Cifrado Cesar (`cifrado_cesar.java`)

El Cifrado Cesar es una tecnica de cifrado por sustitucion monoalfabetica basada en la **aritmetica modular** sobre el anillo de residuos enteros $\mathbb{Z}_{26}$.

#### Representacion Formal del Alfabeto
Se establece un isomorfismo entre el conjunto de letras mayusculas del alfabeto castellano/ingles de 26 letras y el conjunto de enteros $\mathbb{Z}_{26} = \{0, 1, 2, \dots, 25\}$:
$$\text{'A'} \to 0, \quad \text{'B'} \to 1, \quad \dots, \quad \text{'Z'} \to 25$$

#### Funcion de Cifrado
Dado un caracter en claro codificado numericamente como $P \in \mathbb{Z}_{26}$ y una clave secreta de desplazamiento $k \in \mathbb{Z}_{26}$, la funcion de cifrado $E(P, k)$ se define como:
$$E(P, k) = (P + k) \pmod{26}$$

#### Funcion de Descifrado
Para revertir el cifrado y recuperar el mensaje original a partir del criptograma $C \in \mathbb{Z}_{26}$:
$$D(C, k) = (C - k) \pmod{26}$$

*Ajuste de Implementacion:* En lenguajes de programacion como Java, el operador modulo `%` sobre un valor negativo puede arrojar un resultado negativo (ej. $-3 \pmod{26} = -3$). Para garantizar que el residuo pertenezca a $[0, 25]$, se aplica la propiedad de congruencia sumando $26$:
$$D(C, k) = (C - k + 26) \pmod{26}$$

#### Ataque por Fuerza Bruta (Busqueda Exhaustiva de Clave)
Como la cardinalidad del espacio de claves es acotada $(|\mathcal{K}| = 26)$, la seguridad del sistema es $O(1)$. Un atacante genera el conjunto de decryptos posibles:
$$S = \{ D(C, k) \mid k \in [0, 25] \}$$
donde exactamente un $k$ produce el texto plano inteligible en lenguaje natural.

---

### 1.2 RSA de Juguete (`rsa_juguete.java`)

RSA (Rivest-Shamir-Adleman) es un criptosistema de clave publica basado en la dificultad computacional del **Problema de Factorizacion Entera** y el **Teorema de Euler**.

#### 1. Generacion del Modulo y Totiente de Euler
Dados dos numeros primos distintos $p$ y $q$:
- Modulo RSA: 
  $$n = p \cdot q$$
- Funcion Totiente de Euler $\phi(n)$, que cuenta los enteros positivos menores a $n$ coprimos con $n$:
  $$\phi(n) = (p - 1)(q - 1)$$

#### 2. Seleccion del Exponente Publico $e$ y Verificacion con Euclides
El exponente publico $e$ debe ser coprimo con $\phi(n)$:
$$\gcd(e, \phi(n)) = 1$$
El **Algoritmo de Euclides** encuentra el Maximo Comun Divisor aplicando divisiones sucesivas:
$$r_0 = \phi(n), \quad r_1 = e, \quad r_{i-1} = q_i \cdot r_i + r_{i+1}$$
hasta obtener residuo $0$. Si $r_{\text{ultimo}} = 1$, la clave $e$ es valida.

#### 3. Algoritmo de Euclides Extendido e Inverso Modular $d$
La clave privada $d$ es el inverso multiplicativo de $e$ modulo $\phi(n)$:
$$e \cdot d \equiv 1 \pmod{\phi(n)}$$
El Algoritmo de Euclides Extendido encuentra los coeficientes de Bezout $x, y \in \mathbb{Z}$ tales que:
$$e \cdot x + \phi(n) \cdot y = \gcd(e, \phi(n)) = 1$$
Tomando modulo $\phi(n)$ en ambos lados:
$$e \cdot x \equiv 1 \pmod{\phi(n)} \implies d \equiv x \pmod{\phi(n)}$$
Si $x < 0$, se normaliza calculando $d = x + \phi(n)$.

#### 4. Cifrado y Descifrado Modular
- **Cifrado:** $C \equiv M^e \pmod n$
- **Descifrado:** $M \equiv C^d \pmod n$

**Demostracion de Correctitud por el Teorema de Euler:**
Como $e \cdot d \equiv 1 \pmod{\phi(n)}$, existe un entero $k$ tal que $e \cdot d = 1 + k \cdot \phi(n)$.
$$C^d \equiv (M^e)^d = M^{e \cdot d} = M^{1 + k \cdot \phi(n)} = M \cdot (M^{\phi(n)})^k \pmod n$$
Por el Teorema de Euler, $M^{\phi(n)} \equiv 1 \pmod n$ (para $\gcd(M, n) = 1$):
$$C^d \equiv M \cdot (1)^k \equiv M \pmod n$$

#### 5. Potenciacion Modular Binaria
Para computar $base^{exp} \pmod{mod}$ sin desbordar los tipos numericos enteros de 64 bits ($long$), se utiliza la representacion binaria del exponente $exp = \sum b_i 2^i$:
$$a^b \pmod m = \prod_{i: b_i = 1} a^{2^i} \pmod m$$
reduciendo los cuadrados intermedios modulo $m$ en cada paso.

---

### 1.3 Computacion Multipartita Segura - MPC Basico (`MPCBasico.java`)

El protocolo implementa un esquema de **Secreto Compartido Aditivo (Additive Secret Sharing)** sobre el cuerpo finito $\mathbb{Z}_M$ con $M = 1000003$.

#### 1. Fragmentacion Secreta de los Datos (Secret Sharing)
Dada una nota secreta $x \in \mathbb{Z}_M$, el cliente genera tres fragmentos $s_1, s_2, s_3$ tal que:
1. $s_1 \xleftarrow{R} \mathbb{Z}_M$ (muestra aleatoria uniforme).
2. $s_2 \xleftarrow{R} \mathbb{Z}_M$ (muestra aleatoria uniforme).
3. $s_3 = (x - s_1 - s_2) \pmod M$.

**Seguridad de la Informacion (Information-Theoretic Security):**
Cualquier servidor individual $i \in \{1, 2, 3\}$ recibe unicamente $s_i$, el cual es estadisticamente independiente de la nota real $x$. Sin la cooperacion de las 3 partes, la probabilidad condicional es uniforme: $P(x \mid s_i) = P(x) = \frac{1}{M}$.

#### 2. Homomorfismo Aditivo y Reconstruccion
Dada una coleccion de $N$ notas secretas $\{x^{(1)}, x^{(2)}, \dots, x^{(N)}\}$:
Cada servidor $j$ calcula la suma local de sus fragmentos:
$$S_j = \sum_{i=1}^N s_j^{(i)} \pmod M \quad \text{para } j \in \{1, 2, 3\}$$

Al reunir las sumas parciales $S_1, S_2, S_3$, la suma global total $S_{\text{total}}$ se reconstruye aplicando la propiedad asociativa y conmutativa de la adicion modular:
$$S_{\text{total}} \equiv S_1 + S_2 + S_3 \equiv \sum_{i=1}^N (s_1^{(i)} + s_2^{(i)} + s_3^{(i)}) \equiv \sum_{i=1}^N x^{(i)} \pmod M$$

#### 3. Calculo del Promedio
El promedio publico $\bar{x}$ se obtiene dividiendo la suma total entre la cantidad de notas $N$:
$$\bar{x} = \frac{S_{\text{total}}}{N}$$

---

## 2. Teoria de Grafos

### 2.1 Representacion de Grafos y Algoritmo de Dijkstra (`Grafo.java` / `DijkstraDemo.java`)

#### Modelo Matematico del Grafo Ponderado
Un sistema de transporte se representa como un grafo no dirigido ponderado $G = (V, E, w)$, donde:
- $V = \{v_1, v_2, \dots, v_n\}$ es el conjunto de vertices (estaciones).
- $E \subseteq \{\{u, v\} \mid u, v \in V, u \neq v\}$ es el conjunto de aristas no dirigidas (conexiones).
- $w: E \to \mathbb{R}^+$ es la funcion de costo/distancia no negativa asociando cada arista a su peso $w(u, v)$.

#### Algoritmo de Dijkstra
Dijkstra encuentra la ruta de costo minimo desde un vertice origen $s \in V$ a todos los demas vertices.

1. **Inicializacion:**
   $$d[s] = 0, \quad d[v] = \infty \quad \forall v \in V \setminus \{s\}, \quad \pi[v] = \text{NIL} \quad \forall v \in V$$
2. **Propiedad de Relajacion (Relaxation):**
   Para cada arista $\{u, v\} \in E$, si el camino que pasa por $u$ mejora la distancia acumulada hacia $v$:
   $$\text{Si } d[u] + w(u, v) < d[v] \implies d[v] = d[u] + w(u, v), \quad \pi[v] = u$$
3. **Invariante de Extraccion Rapida:**
   Utilizando una cola de prioridad basada en monticulo binario (Min-Heap), el nodo no visitado con menor $d[u]$ se extrae en $O(\log |V|)$, logrando una complejidad global de:
   $$\mathcal{O}((|V| + |E|) \log |V|)$$

#### Reconstruccion del Camino Minimo
Dada la funcion de predecesores $\pi: V \to V \cup \{\text{NIL}\}$, la secuencia unica de vertices en el camino optimo desde $s$ hasta $t$ se reconstruye de manera inversa:
$$\text{Camino}(s, t) = \langle s = v_0, v_1, \dots, v_k = t \rangle \quad \text{donde } v_{i-1} = \pi[v_i]$$

---

### 2.2 Analisis de Cierre de Estacion / Subgrafos Inducidos (`CerrarEstacion.java`)

#### Eliminacion de Vertices y Subgrafo Inducido
El cierre de una estacion $v_c \in V$ produce un nuevo subgrafo inducido $G' = G[V \setminus \{v_c\}] = (V', E')$, donde:
- $V' = V \setminus \{v_c\}$
- $E' = \{ \{u, w\} \in E \mid u \neq v_c \land w \neq v_c \}$

#### Funcion de Impacto de Cierre
Para un par de estaciones origen-destino $(u, v)$ con $u, v \in V'$, la funcion de impacto $\Delta d(u, v)$ compara la distancia en el grafo modificado $d_{G'}(u, v)$ frente a la distancia original $d_G(u, v)$:

$$\Delta d(u, v) = \begin{cases} 
d_{G'}(u, v) - d_G(u, v) & \text{si } d_{G'}(u, v) < \infty \\
\infty & \text{si } d_{G'}(u, v) = \infty \text{ (Desconexion)}
\end{cases}$$

---

## 3. Algebra de Boole

### 3.1 Tablas de Verdad (`Tablas_de_verdad.java`)

Una funcion booleana $f: \{0, 1\}^n \to \{0, 1\}$ asigna un valor de verdad a cada una de las $2^n$ combinaciones posibles del espacio de entrada $\{0, 1\}^n$.

Las operaciones fundamentales sobre el algebra de Boole $(\mathcal{B}, \lor, \land, \neg, 0, 1)$ se definen formalmente como:
- **Conjuncion (AND):** $A \land B = \min(A, B)$
- **Disyuncion (OR):** $A \lor B = \max(A, B)$
- **Negacion (NOT):** $\neg A = 1 - A$
- **Disyuncion Exclusiva (XOR):** $A \oplus B = (A \land \neg B) \lor (\neg A \land B) = (A + B) \pmod 2$

---

### 3.2 Algoritmo de Quine-McCluskey (`QuineMcCluskey.java`)

El algoritmo de Quine-McCluskey es un metodo sistematico computacionalmente exacto para la minimizacion de funciones booleanas a su Forma Normal Disyuntiva (FND) minimal.

#### 1. Minterminos e Implicantes Primos
Dado el conjunto de minterminos $M = \{m_i \mid f(m_i) = 1\}$, se agrupan las representaciones binarias por el peso de Hamming $w(t)$ (cantidad de bits '1').

Dos minterminos $t_1, t_2$ que difieren en exactamente una posicion (distancia de Hamming $d_H(t_1, t_2) = 1$) se combinan aplicando el axioma del elemento complementario:
$$A \cdot B + A \cdot \bar{B} = A \cdot (B + \bar{B}) = A \cdot 1 = A$$
reemplazando el bit variante con el simbolo `-` (don't care).

#### 2. Seleccion de Implicantes Primos Esenciales
Se construye la tabla de cobertura de minterminos:
- Un **Implicante Primo Esencial (EPI)** es aquel que cubre de forma exclusiva a al menos un mintermino $m_k$. Todos los EPIs se incluyen obligatoriamente en la solucion minimal.
- Los minterminos restantes no cubiertos se seleccionan mediante un algoritmo de cobertura de conjuntos (Set Cover Greedy Selection).

#### 3. Verificacion Formal de Equivalencia
La funcion simplificada $f_{\text{simp}}$ es algebraicamente equivalente a la funcion original $f_{\text{orig}}$ si y solo si sus tablas de verdad son identicas en todos sus $2^n$ puntos del dominio:
$$\forall x \in \{0, 1\}^n, \quad f_{\text{orig}}(x) = f_{\text{simp}}(x)$$

---

### 3.3 Algoritmo de Shannon - Entropia de Informacion (`ShannonAlgoritmo.java`)

La **Entropia de Shannon** $H(X)$ cuantifica la cantidad promedio de informacion o incertidumbre asociada a una fuente discreta de informacion $X$.

#### 1. Frecuencia y Probabilidad de Simbolos
Dado un texto o secuencia de entrada de longitud $N = |S|$, el alfabeto discreto de caracteres unicos es $\Sigma = \{c_1, c_2, \dots, c_k\}$.
La frecuencia absoluta de cada caracter $c_i$ es $f(c_i) = \sum_{j=1}^N \mathbb{I}(S[j] = c_i)$.

La probabilidad empírica de aparicion del simbolo $c_i$ se define como:
$$p(c_i) = \frac{f(c_i)}{N}, \quad \text{donde } \sum_{i=1}^k p(c_i) = 1$$

#### 2. Formula de la Entropia de Shannon
La incertidumbre $H(X)$ medida en *bits por simbolo* se calcula mediante la formula de Shannon:
$$H(X) = -\sum_{i=1}^k p(c_i) \log_2 p(c_i)$$

#### 3. Propiedades y Comparacion de Textos
- **Entropia Minima:** $H(X) = 0$ si y solo si el texto es constante/monotono ($p(c_1) = 1$), lo cual representa certidumbre total e informacion nula.
- **Entropia Maxima:** $H(X) = \log_2 k$ cuando los $k$ simbolos son equiprobables ($p(c_i) = \frac{1}{k}$).
- **Comparacion de Textos:** Dados dos textos $S_1$ y $S_2$, si $H(S_1) > H(S_2)$, entonces el texto $S_1$ posee mayor diversidad/aleatoriedad y menor redundancia de informacion que $S_2$.

