# Taller Tercer Corte - Matemáticas Discretas / Programación

## 📋 Descripción del Taller
Este repositorio contiene la solución a los ejercicios del taller del tercer corte, abordando temas de Criptografía, Teoría de Grafos, Álgebra de Boole y Computación Cuántica.

## 👥 Integrantes
- Didier Mejía

## 💻 Lenguaje y Herramientas
- **Lenguaje de Programación:** Java (JDK 17 / JDK 25)
- **Gestor de Proyectos / Construcción:** Maven (`pom.xml`)
- **Librerías externas:** No se utilizan librerías externas adicionales. Se emplean únicamente las librerías estándar del JDK de Java.

## 🚀 Instrucciones para Ejecutar
### Pre-requisitos
- Tener instalado Java JDK 17 o superior.
- Tener instalado Apache Maven o utilizar un IDE como IntelliJ IDEA / Eclipse / VS Code.

### Compilación y Ejecución desde Terminal (Maven)
1. Compilar el proyecto:
   ```bash
   mvn clean compile
   ```
2. Ejecutar la clase principal con menú interactivo:
   ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```

### Ejecución desde IntelliJ IDEA
1. Abrir la carpeta del proyecto en IntelliJ IDEA.
2. Navegar a `src/main/java/org/example/Main.java`.
3. Hacer clic en **Run** (o presionar `Shift + F10`).

---

## 📂 Lista de Ejercicios Desarrollados

### 1. Criptografía (`src/main/java/org/example/criptografia/`)
- [x] **5.1.1 Cifrado César:** Cifrado, descifrado y fuerza bruta (`cifrado_cesar.java`).
- [x] **RSA de Juguete:** Algoritmo de Euclides, inverso modular, cifrado y descifrado (`rsa_juguete.java`).
- [x] **MPC Básico (Computación Multipartita Segura):** Suma y promedio sin revelar datos secretas (`MPCBasico.java`).

### 2. Grafos (`src/main/java/org/example/grafos/`)
- [x] **Estructura de Grafo y Algoritmo de Dijkstra:** Representación de grafo ponderado, algoritmo de Dijkstra y reconstrucción del camino (`Grafo.java` / `DijkstraDemo.java`).
- [x] **Análisis de Cierre de Estación:** Evaluación de impacto al eliminar un vértice del grafo (`CerrarEstacion.java`).

### 3. Álgebra de Boole (`src/main/java/org/example/boole/`)
- [ ] *(Pendiente)* Ejercicios de Álgebra de Boole.

### 4. Computación Cuántica (`src/main/java/org/example/cuantica/`)
- [ ] *(Pendiente)* Ejercicios de Computación Cuántica.

---

## 🧪 Pruebas Unitarias (`src/test/java/org/example/`)

- **Criptografía:**
  - `src/test/java/org/example/criptografia/TestCifradoCesar.java`
  - `src/test/java/org/example/criptografia/TestRsaJuguete.java`
  - `src/test/java/org/example/criptografia/TestMPCBasico.java`
- **Grafos:**
  - `src/test/java/org/example/grafos/TestGrafo.java`
  - `src/test/java/org/example/grafos/TestDijkstra.java`
  - `src/test/java/org/example/grafos/TestCerrarEstacion.java`

---

## 📑 Estructura del Proyecto
```text
taller_tercer_corte_didier_mejia/
├── README.md               <-- Descripción, integrantes, instrucciones y lista de ejercicios
├── pom.xml                 <-- Archivo de configuración Maven / dependencias
├── requirements.txt        <-- Especificación de requerimientos Java
├── docs/                   <-- Documentación con explicación matemática
│   └── explicacion_matematica.md
├── tests/                  <-- Guía de casos de prueba
│   └── casos_de_prueba.md
└── src/                    <-- Código fuente de los ejercicios en JAVA
    ├── main/java/org/example/
    │   ├── Main.java
    │   ├── criptografia/
    │   │   ├── cifrado_cesar.java
    │   │   ├── rsa_juguete.java
    │   │   └── MPCBasico.java
    │   └── grafos/
    │       ├── Grafo.java
    │       ├── DijkstraDemo.java
    │       └── CerrarEstacion.java
    └── test/java/org/example/
        ├── criptografia/
        │   ├── TestCifradoCesar.java
        │   ├── TestRsaJuguete.java
        │   └── TestMPCBasico.java
        └── grafos/
            ├── TestGrafo.java
            ├── TestDijkstra.java
            └── TestCerrarEstacion.java
```
