# Archivos y Casos de Prueba

Este directorio contiene las pruebas e insumos de verificación para comprobar que los programas del taller funcionan correctamente.

## Ubicación del Código de Pruebas Java
En Java (Maven), el código fuente de las pruebas automatizadas se encuentra en:
- `src/test/java/org/example/criptografia/TestCifradoCesar.java`

---

## Casos de Prueba Manuales (Datos de Ejemplo)

### 1. Cifrado César (Criptografía)
- **Caso 1: Cifrar mensaje simple**
  - Entrada: `HOLA MUNDO`, `k = 3`
  - Salida Esperada: `KROD PXQGR`
  
- **Caso 2: Descifrar mensaje con clave conocida**
  - Entrada: `KROD PXQGR`, `k = 3`
  - Salida Esperada: `HOLA MUNDO`

- **Caso 3: Descifrar mensaje mediante Fuerza Bruta**
  - Entrada: `KROD PXQGR`
  - Salida Esperada: Una lista de 26 opciones donde la opción #3 debe ser `HOLA MUNDO`.
