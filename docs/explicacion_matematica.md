# Explicación Matemática de las Soluciones

En este documento explico los fundamentos matemáticos y la lógica detrás de cada uno de los algoritmos que se implementaron en el taller. El objetivo es mostrar cómo las matemáticas teóricas se transforman en código funcional.

---

## 1. Criptografía

### 1.1 Cifrado César (`cifrado_cesar.java`)

El Cifrado César es uno de los métodos de cifrado más antiguos y sencillos. Consiste en desplazar cada letra del mensaje un número determinado de posiciones hacia adelante en el alfabeto.

#### ¿Cómo funciona?
1. **Asignación numérica:** Convertimos cada letra a un número del $0$ al $25$ ($A=0, B=1, \dots, Z=25$).
2. **Fórmula de Cifrado:** Para cifrar un carácter $P$ con una clave $k$, aplicamos la suma modular:
   $$C = (P + k) \pmod{26}$$
   El operador módulo ($\pmod{26}$) nos asegura que si la suma pasa de 25, la cuenta "vuelva a empezar" desde el principio del alfabeto.
3. **Fórmula de Descifrado:** Para regresar al texto original a partir del texto cifrado $C$, restamos el desplazamiento:
   $$P = (C - k + 26) \pmod{26}$$
   *Nota de implementación:* Sumamos $26$ antes del módulo para evitar manejar números negativos en Java.

#### Descifrado por Fuerza Bruta
Como el alfabeto solo tiene 26 letras, la clave solo puede tomar valores entre $0$ y $25$. Para romper el cifrado sin conocer la clave, generamos las 26 variaciones posibles y buscamos cuál produce una frase inteligible.

---

### 1.2 RSA de Juguete (`rsa_juguete.java`)

El algoritmo RSA es un sistema de criptografía de clave pública. Su seguridad radica en que es muy fácil multiplicar dos números primos grandes, pero extremadamente difícil descomponer el resultado (factorizar) para recuperar los primos originales.

#### Pasos Matemáticos del Algoritmo:
1. **Generación de Claves:**
   - Escogemos dos números primos $p$ y $q$.
   - Calculamos el módulo $n = p \times q$.
   - Calculamos la función totiente de Euler:
     $$\phi(n) = (p - 1) \times (q - 1)$$
     $\phi(n)$ nos dice cuántos enteros menores que $n$ son coprimos con $n$.

2. **Elección de la Clave Pública ($e$):**
   - Elegimos un número $e$ tal que no comparta divisores con $\phi(n)$, es decir, $\gcd(e, \phi(n)) = 1$. En el código usamos el **Algoritmo de Euclides** para comprobar que su Máximo Común Divisor sea 1.

3. **Cálculo de la Clave Privada ($d$):**
   - Calculamos el inverso modular de $e$ respecto a $\phi(n)$:
     $$e \times d \equiv 1 \pmod{\phi(n)}$$
   - Usamos el **Algoritmo de Euclides Extendido** para despejar $d$. Esto garantiza que $(M^e)^d \equiv M \pmod n$.

4. **Cifrado y Descifrado:**
   - **Cifrado:** Convertimos el mensaje en un número $M$ y calculamos el texto cifrado $C$:
     $$C = M^e \pmod n$$
   - **Descifrado:** Usando la clave privada $d$, recuperamos el mensaje original:
     $$M = C^d \pmod n$$

---

### 1.3 Computación Multipartita Segura - MPC Básico (`MPCBasico.java`)

El objetivo de MPC (Multi-Party Computation) es calcular el promedio de varias notas secretas sin que ningún servidor ni participante conozca las notas individuales de los demás.

#### ¿Cómo funciona el Secreto Compartido?
1. **División en Fragmentos:** Para cada nota secreta $x$, generamos tres números aleatorios $s_1, s_2, s_3$ que sumados (en aritmética modular) dan la nota original:
   $$x \equiv (s_1 + s_2 + s_3) \pmod M$$
   donde $M$ es un primo grande (usamos $M = 1000003$).
2. **Distribución:** Le entregamos $s_1$ al Servidor 1, $s_2$ al Servidor 2 y $s_3$ al Servidor 3. Por separado, cada fragmento parece un número aleatorio sin sentido y no revela nada de la nota real.
3. **Cálculo Distribuido:**
   - Cada servidor suma sus fragmentos locales recibidos: $S_1 = \sum s_1$, $S_2 = \sum s_2$, $S_3 = \sum s_3$.
4. **Reconstrucción:** Juntamos las tres sumas parciales para obtener la suma total:
   $$\text{Suma Total} = (S_1 + S_2 + S_3) \pmod M$$
5. **Promedio:** Finalmente, dividimos la $\text{Suma Total}$ entre el número de notas.

---

## 2. Teoría de Grafos

### 2.1 Algoritmo de Dijkstra (`Grafo.java` / `DijkstraDemo.java`)

Utilizamos grafos para modelar redes de transporte, donde las estaciones son **vértices** y las rutas entre ellas son **aristas** con un costo o distancia asociado.

#### ¿Cómo funciona Dijkstra?
El Algoritmo de Dijkstra encuentra la ruta más corta desde una estación de origen a todas las demás estaciones del sistema:
1. **Inicialización:** Le asignamos una distancia de $0$ a la estación de origen y una distancia de $\infty$ (infinito) al resto.
2. **Exploración:** En cada paso, tomamos la estación visitada no procesada que tenga la menor distancia acumulada.
3. **Relajación de Aristas:** Para cada vecina de la estación actual, verificamos si llegar a ella a través de la estación actual reduce su distancia total:
   $$\text{Si } \text{distancia}[u] + \text{peso}(u, v) < \text{distancia}[v] \implies \text{actualizamos } \text{distancia}[v]$$
4. **Guardado de Ruta:** Guardamos de dónde venimos ($\text{predecesor}$) para poder reconstruir el camino exacto punto por punto al finalizar.

---

### 2.2 Análisis de Cierre de Estación (`CerrarEstacion.java`)

Para evaluar el impacto de cerrar una estación por mantenimiento o emergencia:
1. **Grafo Modificado:** Eliminamos la estación seleccionada y todas sus conexiones asociadas del grafo.
2. **Comparación de Distancias:** Volvemos a ejecutar Dijkstra en el nuevo grafo y comparamos el costo de viajar entre pares de estaciones antes y después del cierre:
   $$\Delta \text{distancia} = \text{distancia}_{\text{después}} - \text{distancia}_{\text{antes}}$$
3. **Diagnóstico:**
   - Si la distancia aumenta, determinamos el nivel de afectación.
   - Si una ruta ya no se puede realizar, indicamos que las estaciones quedaron desconectadas ($\infty$).

---

## 3. Álgebra de Boole

### 3.1 Tablas de Verdad (`Tablas_de_verdad.java`)

Las tablas de verdad permiten evaluar todos los posibles escenarios de una función lógica de variables binarias ($0$ o $1$).

#### Operaciones Lógicas Fundamentales:
- **AND ($\land$):** Es $1$ solo si ambas entradas son $1$.
- **OR ($\lor$):** Es $1$ si al menos una entrada es $1$.
- **NOT ($\neg$):** Invierte el valor ($0 \to 1, 1 \to 0$).
- **XOR ($\oplus$):** Es $1$ si las entradas son diferentes entre sí.

Para $n$ variables, la tabla evalúa exactamente $2^n$ combinaciones de entrada para determinar la salida correspondiente.

---

### 3.2 Algoritmo de Quine-McCluskey (`QuineMcCluskey.java`)

Quine-McCluskey es un algoritmo que simplifica expresiones booleanas a su forma más corta equivalente.

#### Pasos de Simplificación:
1. **Agrupación por Bit-count:** Representamos los mintérminos en binario y los agrupamos según cuántos unos ('1') tienen.
2. **Combinación:** Comparamos grupos adyacentes. Si dos términos difieren únicamente en una posición de bit, los combinamos reemplazando ese bit cambiante por un guion `-` (término *don't care*). Esto aplica la regla algebraica:
   $$A \cdot B + A \cdot \bar{B} = A \cdot (B + \bar{B}) = A \cdot 1 = A$$
3. **Selección de Implicantes Primos:** Repetimos el proceso hasta que no se puedan combinar más términos. Seleccionamos la cantidad mínima de implicantes que cubran todos los mintérminos originales.
4. **Verificación:** Evaluamos la expresión simplificada y la original en una tabla de verdad para comprobar que arrojan exactamente los mismos resultados.

---

### 3.3 Algoritmo de Shannon - Entropía de Información (`ShannonAlgoritmo.java`)

La Entropía de Shannon mide la cantidad de incertidumbre/información que contiene un texto o conjunto de datos.

#### ¿Cómo la calculamos?
1. **Frecuencia y Probabilidad:** Para un texto de longitud $N$, contamos cuántas veces aparece cada carácter $c_i$ y calculamos su probabilidad de aparición:
   $$p(c_i) = \frac{\text{frecuencia}(c_i)}{N}$$
2. **Fórmula de Entropía:** Calculamos la entropía $H$ en bits por carácter mediante la ecuación de Shannon:
   $$H = -\sum p(c_i) \log_2(p(c_i))$$

#### Interpretación de Resultados:
- **Texto repetitivo (ej: `"AAAAA"`):** Al no haber variación, $p(A) = 1.0$, por lo que $H = 0$. Esto significa que no hay incertidumbre ni sorpresa en los datos, significa que el texto tiene poca información.
- **Texto variado (ej: `"ABCD"`):** Cada letra tiene probabilidad $0.25$, por lo que $H = 2.0$ bits. Cuanto mayor sea la entropía variado e impredecible es el texto, por lo que más información tendrá.
- **Comparación entre textos:** Permite determinar cuál de dos textos contiene mayor diversidad de información comparando sus valores de $H$.
