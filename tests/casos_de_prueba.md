# Archivos y Casos de Prueba del Taller

Este documento contiene los casos de prueba detallados para verificar que todas las funcionalidades del taller (Criptografía y Teoría de Grafos) operen de acuerdo con las especificaciones del profesor.

---

## 📂 Ubicación de los Scripts de Prueba Automatizada en Java
Todas las pruebas unitarias automatizadas están implementadas en Java y se encuentran organizadas en `src/test/java/org/example/`:

- **Criptografía:**
  - `src/test/java/org/example/criptografia/TestCifradoCesar.java`
  - `src/test/java/org/example/criptografia/TestRsaJuguete.java`
  - `src/test/java/org/example/criptografia/TestMPCBasico.java`
- **Grafos:**
  - `src/test/java/org/example/grafos/TestGrafo.java`
  - `src/test/java/org/example/grafos/TestDijkstra.java`
  - `src/test/java/org/example/grafos/TestCerrarEstacion.java`

---

## 🧪 Detalle de Casos de Prueba Manuales y Esperados

### 1. Cifrado César (`cifrado_cesar.java`)

| Caso de Prueba | Texto de Entrada | Clave ($k$) | Resultado Esperado | Explicación |
| :--- | :--- | :--- | :--- | :--- |
| **Cifrar mensaje** | `HOLA MUNDO` | `3` | `KROD PXQGR` | Aplica desplazamiento $+3$ respetando espacios. |
| **Descifrar mensaje** | `KROD PXQGR` | `3` | `HOLA MUNDO` | Aplica desplazamiento $-3$ modular ($+26 \pmod{26}$). |
| **Fuerza Bruta** | `KROD PXQGR` | Desconocida | 26 combinaciones (la opción $k=3$ retorna `HOLA MUNDO`) | Recorre todas las 26 claves del alfabeto. |

---

### 2. RSA de Juguete (`rsa_juguete.java`)

**Caso de Prueba Obligatorio del Enunciado:**
- **Entradas:** $p = 61$, $q = 53$, $e = 17$, Mensaje $M = 65$

| Parámetro / Paso | Fórmula Matemática | Valor Esperado |
| :--- | :--- | :--- |
| **Módulo $n$** | $n = p \times q = 61 \times 53$ | **`3233`** |
| **Totiente $\phi(n)$** | $\phi(n) = (p-1)(q-1) = 60 \times 52$ | **`3120`** |
| **Validación $e$** | $\gcd(e, \phi(n)) = \gcd(17, 3120)$ | **`1`** (Válido) |
| **Clave Privada $d$** | Inverso Modular: $17 \times d \equiv 1 \pmod{3120}$ | **`2753`** |
| **Cifrado $C$** | $C = M^e \pmod n = 65^{17} \pmod{3233}$ | **`2790`** |
| **Descifrado $M$** | $M = C^d \pmod n = 2790^{2753} \pmod{3233}$ | **`65`** |

**Caso de Excepción (Exponente Inválido):**
- **Entradas:** $p = 61$, $q = 53$, $e = 18$
- **Resultado Esperado:** Lanza `IllegalArgumentException` indicando que $\gcd(18, 3120) = 6 \neq 1$.

---

### 3. Computación Multipartita Segura - MPC Básico (`MPCBasico.java`)

**Caso de Ejemplo con Notas:**
- **Entrada:** Lista de notas `[40, 35, 50, 25]`, Módulo $M = 1000003$

| Paso del Protocolo | Acción | Resultado Esperado |
| :--- | :--- | :--- |
| **1. División de Notas** | Generar partes aleatorias $s_1, s_2, s_3$ para cada nota | Ningún servidor recibe la nota real individual. |
| **2. Suma por Servidor** | Cada servidor suma sus partes recibidas módulo $M$ | Tres sumas parciales aleatorias $S_1, S_2, S_3$. |
| **3. Suma Total** | Reconstruir $(S_1 + S_2 + S_3) \pmod M$ | **`150`** |
| **4. Promedio** | $\text{Suma Total} / \text{Cantidad de Notas} = 150 / 4$ | **`37.5`** |

---

### 4. Grafo y Algoritmo de Dijkstra (`Grafo.java` / `DijkstraDemo.java`)

**Grafo del Sistema de Transporte:**
Aristas: `(Portal-Calle26:12)`, `(Portal-Museo:5)`, `(Museo-Calle26:8)`, `(Calle26-Centro:6)`, `(Museo-Centro:15)`, `(Centro-Universidad:9)`, `(Calle26-Universidad:20)`, `(Universidad-Parque:7)`, `(Museo-Estadio:10)`, `(Estadio-Centro:4)`, `(Estadio-Terminal:11)`, `(Terminal-Parque:6)`.

| Origen | Destino | Distancia Mínima | Camino Más Corto Esperado |
| :--- | :--- | :--- | :--- |
| `Portal` | `Parque` | **`32`** | `Portal -> Museo -> Estadio -> Terminal -> Parque` |
| `Museo` | `Universidad` | **`23`** | `Museo -> Calle26 -> Centro -> Universidad` |
| `Centro` | `Centro` | **`0`** | `Centro` |
| `A` *(Desconectado)* | `C` | **`Integer.MAX_VALUE`** | `null` |

---

### 5. Análisis de Cierre de Estación (`CerrarEstacion.java`)

**Impacto al Cerrar la Estación Central ("Centro"):**

| Par (Origen $\to$ Destino) | Distancia Antes | Distancia Después | Diferencia | Estado |
| :--- | :--- | :--- | :--- | :--- |
| `Portal` $\to$ `Parque` | 32 | 32 | 0 | **`SIN CAMBIO`** |
| `Museo` $\to$ `Universidad` | 23 | 28 | $+5$ | **`MÁS LARGO`** |
| `Portal` $\to$ `Universidad` | 26 | 31 | $+5$ | **`MÁS LARGO`** |
| `Estadio` $\to$ `Universidad` | 13 | 24 | $+11$ | **`MÁS LARGO`** |
| `Calle26` $\to$ `Terminal` | 20 | 28 | $+8$ | **`MÁS LARGO`** |

**Caso de Desconexión (Grafo en línea $A-B-C-D-E$, cerrando el nodo $C$):**
- $A \to E$: Estado **`DESCONECTADO`** (Distancia: `N/A`)
- $B \to D$: Estado **`DESCONECTADO`** (Distancia: `N/A`)
- $A \to B$: Estado **`SIN CAMBIO`** (Distancia: `2`)
