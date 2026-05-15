# Laboratorio: Programación Orientada a Objetos - Polimorfismo en Java

Este proyecto es una solución completa para un laboratorio de POO que utiliza interfaces, polimorfismo, clases adicionales y expresiones lambda avanzadas en Java.

## Estructura del Proyecto

- `src`: Contiene los archivos fuente de la solución (`Product.java`, `Discountable.java`, `Electronic.java`, `Accessory.java`, `Store.java`, `Main.java`).
- `test`: Contiene las pruebas unitarias para validar la implementación completa.
- `lib`: Contiene las dependencias necesarias (`junit-platform-console-standalone.jar`).
- `bin`: Carpeta de archivos compilados.

## Requerimientos y Distribución de Puntaje (100 Puntos)

### Parte 1: Estructura Base y Electrónicos (60 Puntos)
1.  **Interfaz `Product`**: Debe definir `getName()` y `getPrice()`.
2.  **Interfaz `Discountable`**: Debe ser `@FunctionalInterface` con `applyDiscount(Product)`.
3.  **Clase `Electronic`**: Implementación básica de `Product`.
4.  **Clase `Store`**: Gestión de productos y aplicación de descuentos simples.

### Parte 2: Accesorios y Descuentos Complejos (40 Puntos)
1.  **Clase `Accessory`**: Nueva clase que implementa `Product`.
2.  **Descuentos Variables**: Uso de lambdas con lógica condicional (ej. descuentos basados en el precio).
3.  **Descuentos Combinados**: Implementación de lógica múltiple en una sola interfaz funcional (ej. porcentaje + descuento fijo).

## Evaluación y Pruebas

Se han implementado **12 tests** en total para validar la solución completa.

### Cómo ejecutar los tests

1.  **Compilación**:
    ```bash
    javac -cp "lib/junit-platform-console-standalone.jar" -d bin src/*.java test/*.java
    ```

2.  **Ejecución de Tests (Detallada)**:
    ```bash
    java -jar lib/junit-platform-console-standalone.jar --class-path bin --scan-class-path
    ```

### Sistema de Calificación Automática

Para obtener un reporte detallado con la nota final calculada, ejecute:

```bash
java -cp "bin;lib/junit-platform-console-standalone.jar" Grader
```

Este comando mostrará un reporte desglosado por partes y la **NOTA FINAL** sobre 100 puntos.

### Criterios de Calificación

- **Parte 1 (60 pts)**: 8 tests. Cada test fallido resta **7.5 puntos**.
- **Parte 2 (40 pts)**: 4 tests. Cada test fallido resta **10.0 puntos**.
- **Nota Máxima**: 100 puntos.

## Dependencias

El proyecto utiliza `junit-platform-console-standalone.jar` en `lib`. No se requiere instalar herramientas adicionales.
