# Taller Tercer Corte - Matemáticas Discretas / Programación

## 📋 Descripción del Taller
Este repositorio contiene la solución a los ejercicios del taller del tercer corte, abordando temas de Criptografía, Teoría de Grafos, Álgebra de Boole y Computación Cuántica.

## 👥 Integrantes
- Didier Mejía

## 💻 Lenguaje y Herramientas
- **Lenguaje de Programación:** Java (JDK 25)
- **Gestor de Proyectos / Construcción:** Maven (`pom.xml`)
- **Librerías externas:** No se utilizan librerías externas adicionales. Se emplean únicamente las librerías estándar del JDK de Java.

## 🚀 Instrucciones para Ejecutar
### Pre-requisitos
- Tener instalado Java JDK 17 o superior (recomendado JDK 25).
- Tener instalado Apache Maven o utilizar un IDE como IntelliJ IDEA / Eclipse / VS Code.

### Compilación y Ejecución desde Terminal (Maven)
1. Compilar el proyecto:
   ```bash
   mvn clean compile
   ```
2. Ejecutar la clase principal:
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
- [x] **5.1.1 Cifrado César:** Cifrado y descifrado de mensajes aplicando desplazamiento modular (`cifrado_cesar.java`).

### 2. Grafos (`src/main/java/org/example/grafos/`)
- [ ] *(Pendiente)* Ejercicios de Grafos.

### 3. Álgebra de Boole (`src/main/java/org/example/boole/`)
- [ ] *(Pendiente)* Ejercicios de Álgebra de Boole.

### 4. Computación Cuántica (`src/main/java/org/example/cuantica/`)
- [ ] *(Pendiente)* Ejercicios de Computación Cuántica.

---

## 📑 Estructura del Proyecto
```text
taller_tercer_corte_didier_mejia/
├── README.md               <-- Descripción, integrantes, instrucciones y lista de ejercicios
├── pom.xml                 <-- Archivo de configuración Maven / dependencias
├── docs/                   <-- Documentación con explicación matemática
│   └── explicacion_matematica.md
├── tests/                  <-- Archivos y casos de prueba
│   └── casos_de_prueba.md
└── src/                    <-- Código fuente de los ejercicios
    ├── main/java/
    │   └── org/example/
    │       ├── Main.java
    │       ├── criptografia/
    │       ├── grafos/
    │       ├── boole/
    │       └── cuantica/
    └── test/java/
```
