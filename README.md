# Taller Tercer Corte - Matematicas Discretas / Programacion

## Descripcion del Taller
Este repositorio contiene la solucion a los ejercicios del taller del tercer corte, abordando temas de Criptografia, Teoria de Grafos, Algebra de Boole y Computacion Cuantica.

## Integrantes
- Didier Mejia

## Lenguaje y Herramientas
- **Lenguaje de Programacion:** Java (JDK 17 / JDK 25)
- **Gestor de Proyectos / Construccion:** Maven (`pom.xml`)
- **Librerias externas:** No se utilizan librerias externas adicionales. Se emplean unicamente las librerias estandar del JDK de Java.

## Instrucciones para Ejecutar
### Pre-requisitos
- Tener instalado Java JDK 17 o superior.
- Tener instalado Apache Maven o utilizar un IDE como IntelliJ IDEA / Eclipse / VS Code.

### Compilacion y Ejecucion desde Terminal (Maven)
1. Compilar el proyecto:
   ```bash
   mvn clean compile
   ```
2. Ejecutar la clase principal con menu interactivo:
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```

### Ejecucion desde IntelliJ IDEA
1. Abrir la carpeta del proyecto en IntelliJ IDEA.
2. Navegar a `src/main/java/org/example/Main.java`.
3. Hacer clic en **Run** (o presionar `Shift + F10`).

---

## Lista de Ejercicios Desarrollados

### 1. Criptografia (`src/main/java/org/example/criptografia/`)
- [x] **5.1.1 Cifrado Cesar:** Cifrado, descifrado y fuerza bruta (`cifrado_cesar.java`).
- [x] **RSA de Juguete:** Algoritmo de Euclides, inverso modular, cifrado y descifrado (`rsa_juguete.java`).
- [x] **MPC Basico (Computacion Multipartita Segura):** Suma y promedio sin revelar datos secretas (`MPCBasico.java`).

### 2. Grafos (`src/main/java/org/example/grafos/`)
- [x] **Estructura de Grafo y Algoritmo de Dijkstra:** Representacion de grafo ponderado, algoritmo de Dijkstra y reconstruccion del camino (`Grafo.java` / `DijkstraDemo.java`).
- [x] **Analisis de Cierre de Estacion:** Evaluacion de impacto al eliminar un vertice del grafo (`CerrarEstacion.java`).

### 3. Algebra de Boole (`src/main/java/org/example/boole/`)
- [x] **Tablas de Verdad:** Evaluacion exhaustiva y especifica de expresiones booleanas (`Tablas_de_verdad.java`).
- [x] **Algoritmo de Quine-McCluskey:** Simplificacion de funciones booleanas y verificacion de equivalencia (`QuineMcCluskey.java`).
- [x] **Algoritmo de Shannon:** Entropia de informacion, analisis individual y comparacion de textos (`ShannonAlgoritmo.java`).

### 4. Computacion Cuantica (`src/main/java/org/example/cuantica/`)
- [ ] *(Pendiente)* Ejercicios de Computacion Cuantica.

---

## Pruebas Unitarias (`src/test/java/org/example/`)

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

## Estructura del Proyecto
```text
taller_tercer_corte_didier_mejia/
├── README.md               <-- Descripcion, integrantes, instrucciones y lista de ejercicios
├── pom.xml                 <-- Archivo de configuracion Maven / dependencias
├── requirements.txt        <-- Especificacion de requerimientos Java
├── docs/                   <-- Documentacion con explicacion matematica
│   └── explicacion_matematica.md
├── tests/                  <-- Guia de casos de prueba
│   └── casos_de_prueba.md
└── src/                    <-- Codigo fuente de los ejercicios en JAVA
    ├── main/java/org/example/
    │   ├── Main.java
    │   ├── criptografia/
    │   │   ├── cifrado_cesar.java
    │   │   ├── rsa_juguete.java
    │   │   └── MPCBasico.java
    │   ├── grafos/
    │   │   ├── Grafo.java
    │   │   ├── DijkstraDemo.java
    │   │   └── CerrarEstacion.java
    │   └── boole/
    │       ├── Tablas_de_verdad.java
    │       ├── QuineMcCluskey.java
    │       └── ShannonAlgoritmo.java
    └── test/java/org/example/
        ├── criptografia/
        │   ├── TestCifradoCesar.java
        │   ├── TestRsaJuguete.java
        │   └── TestMPCBasico.java
        ├── grafos/
        │   ├── TestGrafo.java
        │   ├── TestDijkstra.java
        │   └── TestCerrarEstacion.java
        └── boole/
            ├── TestTablasDeVerdad.java
            ├── TestQuineMcCluskey.java
            └── TestShannonAlgoritmo.java
```
