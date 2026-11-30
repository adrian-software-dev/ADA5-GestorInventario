# ADA 5 - Gestor de Inventario

**Asignatura:** Construcción de Software

Universidad Autónoma de Yucatán 
Facultad de Matemáticas

**Alumno:** Cesar Adrian Dominguez Franco

## Descripción

Este proyecto tiene como objetivo corregir los defectos encontrados en una clase heredada llamada GestorInventario. Para realizar las correcciones se utilizaron pruebas unitarias con JUnit 5, control de versiones con Git y documentación mediante Javadoc.

La clase permite calcular precios con descuentos, verificar las existencias de productos y generar códigos de lote.

## Defectos corregidos

- Se agregó una validación para evitar descuentos negativos o superiores al 100%.
- Se corrigió la comparación de existencias para permitir solicitudes cuya cantidad sea igual al stock disponible.
- Se agregó una validación para evitar números de lote negativos o iguales a cero.

## Pruebas unitarias

Se implementaron 16 pruebas unitarias utilizando JUnit 5. Las pruebas verifican casos normales, casos límite y entradas inválidas.

Las pruebas siguen la estructura AAA (Arrange, Act, Assert) y los principios FIRST. Se utilizan las aserciones assertEquals, assertTrue, assertFalse, assertNull y assertThrows.

Antes de realizar las correcciones, se espera que cinco pruebas fallen debido a los defectos del código original. Después de aplicar las correcciones, las 16 pruebas deben ejecutarse correctamente.

## Requisitos

- Java JDK 17 o superior.
- Apache Maven.
- Git.

## Ejecución de las pruebas

Ejecutar el siguiente comando desde la carpeta principal del proyecto:

`mvn clean test`

## Documentación

El código fuente se encuentra documentado mediante Javadoc. La documentación HTML se encuentra en la carpeta docs.

Puede consultarse abriendo el archivo [docs/index.html](docs/index.html) de manera local en un navegador.

Para generar nuevamente la documentación se puede ejecutar:

`javadoc -d docs -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -author -version src/main/java/GestorInventario.java`

## Control de versiones

El código original se registró en la rama main. Las pruebas unitarias, las correcciones y la documentación se desarrollaron en una rama independiente llamada feature-pruebas-doc.

Al finalizar, los cambios se integraron en la rama principal.

## Historial de versiones

| Versión | Descripción |
|---|---|
| 1.0 | Código original proporcionado en la actividad. |
| 1.1 | Incorporación de las pruebas unitarias. |
| 1.2 | Corrección de los defectos encontrados. |
| 1.3 | Documentación del código mediante Javadoc y README. |