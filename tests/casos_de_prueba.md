# Archivos y Casos de Prueba del Taller

Este documento contiene los casos de prueba detallados para verificar que todas las funcionalidades del taller (Criptografia, Teoria de Grafos y Algebra de Boole) operen de acuerdo con las especificaciones del profesor.

---

## Ubicacion de los Scripts de Prueba Automatizada en Java
Todas las pruebas unitarias automatizadas estan implementadas en Java y se encuentran organizadas en `src/test/java/org/example/`:

- **Criptografia:**
  - `src/test/java/org/example/criptografia/TestCifradoCesar.java`
  - `src/test/java/org/example/criptografia/TestRsaJuguete.java`
  - `src/test/java/org/example/criptografia/TestMPCBasico.java`
- **Grafos:**
  - `src/test/java/org/example/grafos/TestGrafo.java`
  - `src/test/java/org/example/grafos/TestDijkstra.java`
  - `src/test/java/org/example/grafos/TestCerrarEstacion.java`
- **Algebra de Boole:**
  - `src/test/java/org/example/boole/TestTablasDeVerdad.java`
  - `src/test/java/org/example/boole/TestQuineMcCluskey.java`
  - `src/test/java/org/example/boole/TestShannonAlgoritmo.java`

---

## Detalle de Casos de Prueba Manuales y Esperados

### 1. Cifrado Cesar (`cifrado_cesar.java`)

| Caso de Prueba | Texto de Entrada | Clave ($k$) | Resultado Esperado | Explicacion |
| :--- | :--- | :--- | :--- | :--- |
| **Cifrar mensaje** | `HOLA MUNDO` | `3` | `KROD PXQGR` | Aplica desplazamiento $+3$ respetando espacios. |
| **Descifrar mensaje** | `KROD PXQGR` | `3` | `HOLA MUNDO` | Aplica desplazamiento $-3$ modular ($+26 \pmod{26}$). |
| **Fuerza Bruta** | `KROD PXQGR` | Desconocida | 26 combinaciones (la opcion $k=3$ retorna `HOLA MUNDO`) | Recorre todas las 26 claves del alfabeto. |

---

### 2. RSA de Juguete (`rsa_juguete.java`)

**Caso de Prueba Obligatorio del Enunciado:**
- **Entradas:** $p = 61$, $q = 53$, $e = 17$, Mensaje $M = 65$

| Parametro / Paso | Formula Matematica | Valor Esperado |
| :--- | :--- | :--- |
| **Modulo $n$** | $n = p \times q = 61 \times 53$ | **`3233`** |
| **Totiente $\phi(n)$** | $\phi(n) = (p-1)(q-1) = 60 \times 52$ | **`3120`** |
| **Validacion $e$** | $\gcd(e, \phi(n)) = \gcd(17, 3120)$ | **`1`** (Valido) |
| **Clave Privada $d$** | Inverso Modular: $17 \times d \equiv 1 \pmod{3120}$ | **`2753`** |
| **Cifrado $C$** | $C = M^e \pmod n = 65^{17} \pmod{3233}$ | **`2790`** |
| **Descifrado $M$** | $M = C^d \pmod n = 2790^{2753} \pmod{3233}$ | **`65`** |

**Caso de Excepcion (Exponente Invalido):**
- **Entradas:** $p = 61$, $q = 53$, $e = 18$
- **Resultado Esperado:** Lanza `IllegalArgumentException` indicando que $\gcd(18, 3120) = 6 \neq 1$.

---

### 3. Computacion Multipartita Segura - MPC Basico (`MPCBasico.java`)

**Caso de Ejemplo con Notas:**
- **Entrada:** Lista de notas `[40, 35, 50, 25]`, Modulo $M = 1000003$

| Paso del Protocolo | Accion | Resultado Esperado |
| :--- | :--- | :--- |
| **1. Division de Notas** | Generar partes aleatorias $s_1, s_2, s_3$ para cada nota | Ningun servidor recibe la nota real individual. |
| **2. Suma por Servidor** | Cada servidor suma sus partes recibidas modulo $M$ | Tres sumas parciales aleatorias $S_1, S_2, S_3$. |
| **3. Suma Total** | Reconstruir $(S_1 + S_2 + S_3) \pmod M$ | **`150`** |
| **4. Promedio** | $\text{Suma Total} / \text{Cantidad de Notas} = 150 / 4$ | **`37.5`** |

---

### 4. Grafo y Algoritmo de Dijkstra (`Grafo.java` / `DijkstraDemo.java`)

**Grafo del Sistema de Transporte:**
Aristas: `(Portal-Calle26:12)`, `(Portal-Museo:5)`, `(Museo-Calle26:8)`, `(Calle26-Centro:6)`, `(Museo-Centro:15)`, `(Centro-Universidad:9)`, `(Calle26-Universidad:20)`, `(Universidad-Parque:7)`, `(Museo-Estadio:10)`, `(Estadio-Centro:4)`, `(Estadio-Terminal:11)`, `(Terminal-Parque:6)`.

| Origen | Destino | Distancia Minima | Camino Mas Corto Esperado |
| :--- | :--- | :--- | :--- |
| `Portal` | `Parque` | **`32`** | `Portal -> Museo -> Estadio -> Terminal -> Parque` |
| `Museo` | `Universidad` | **`23`** | `Museo -> Calle26 -> Centro -> Universidad` |
| `Centro` | `Centro` | **`0`** | `Centro` |
| `A` *(Desconectado)* | `C` | **`Integer.MAX_VALUE`** | `null` |

---

### 5. Analisis de Cierre de Estacion (`CerrarEstacion.java`)

**Impacto al Cerrar la Estacion Central ("Centro"):**

| Par (Origen $\to$ Destino) | Distancia Antes | Distancia Despues | Diferencia | Estado |
| :--- | :--- | :--- | :--- | :--- |
| `Portal` $\to$ `Parque` | 32 | 32 | 0 | **`SIN CAMBIO`** |
| `Museo` $\to$ `Universidad` | 23 | 28 | $+5$ | **`MAS LARGO`** |
| `Portal` $\to$ `Universidad` | 26 | 31 | $+5$ | **`MAS LARGO`** |
| `Estadio` $\to$ `Universidad` | 13 | 24 | $+11$ | **`MAS LARGO`** |
| `Calle26` $\to$ `Terminal` | 20 | 28 | $+8$ | **`MAS LARGO`** |

---

### 6. Tablas de Verdad (`Tablas_de_verdad.java`)

| Expresion Evaluada | Caso de Entrada | Resultado Esperado |
| :--- | :--- | :--- |
| `(A AND B) OR (NOT C)` | $A=1, B=1, C=0$ | **`1 (true)`** |
| `(A AND B) OR (NOT C)` | $A=0, B=1, C=1$ | **`0 (false)`** |
| `(A XOR B) AND C` | $A=1, B=0, C=1$ | **`1 (true)`** |
| `(A OR B) AND (NOT A OR C)` | $A=1, B=0, C=1$ | **`1 (true)`** |

---

### 7. Algoritmo de Quine-McCluskey (`QuineMcCluskey.java`)

| Minterminos de Entrada | Numero de Variables | Expresion Simplificada Esperada | Verificacion de Equivalencia |
| :--- | :--- | :--- | :--- |
| `{1, 3, 5, 7}` | 3 ($A, B, C$) | `(C)` | **IGUALES (true)** |
| `{0, 2, 4, 6}` | 3 ($A, B, C$) | `(NOT C)` | **IGUALES (true)** |
| `{0, 1, 2, 3, 8, 9, 10, 11}` | 4 ($A, B, C, D$) | `(NOT B)` | **IGUALES (true)** |

---

### 8. Algoritmo de Shannon - Entropia de Informacion (`ShannonAlgoritmo.java`)

| Caso de Prueba | Texto(s) de Entrada | Entropia Esperada ($H$) | Explicacion |
| :--- | :--- | :--- | :--- |
| **Texto Monotono** | `AAAAA` | **`0.000000`** | Solo 1 simbolo ($p(A)=1.0$), incertidumbre nula. |
| **Texto Equiprobable** | `ABCD` | **`2.000000`** | 4 simbolos equiprobables ($p_i=0.25$), $H = -\sum 0.25 \log_2(0.25) = 2.0$. |
| **Comparacion de Textos** | `Texto 1: ABCD`, `Texto 2: AAAA` | $H_1 = 2.0 > H_2 = 0.0$ | `Texto 1` posee mayor entropia e incertidumbre (menos repetitivo). |

