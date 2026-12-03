# Sistema de Impresión en Red con Polimorfismo en Java

## Descripción

Este proyecto implementa un sistema de impresión en red utilizando **programación orientada a objetos, herencia, abstracción y polimorfismo**.

El sistema permite administrar diferentes tipos de impresoras desde un servidor central, controlar sus niveles de insumos y enviar documentos a todas las impresoras registradas.

Se implementan tres tipos de impresoras:

- **Impresora láser:** utiliza tóner y consume un 3% por trabajo.
- **Impresora de tinta:** imprime a color y consume un 8% por trabajo. Requiere un nivel mínimo de tinta del 5%.
- **Impresora matricial:** utiliza cinta y consume un 2% por trabajo.

Cada impresora implementa su propio comportamiento de impresión y proporciona información sobre su estado operativo.

## Funcionamiento del programa

El programa realiza las siguientes operaciones:

1. Crea un servidor de impresión.
2. Registra tres impresoras de diferentes tecnologías.
3. Muestra el estado operativo inicial de cada dispositivo.
4. Envía el documento `Reporte_Mensual_Finanzas.pdf` a todas las impresoras.
5. Envía el documento `Factura_0001-00004821.txt` a todas las impresoras.
6. Cada dispositivo verifica si tiene suficientes insumos antes de imprimir.
7. Si la impresión se realiza correctamente, se descuenta el consumo correspondiente.
8. Finalmente, el servidor muestra el estado actualizado de todas las impresoras.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `Impresora` | Clase abstracta que define los atributos y comportamientos comunes de las impresoras. |
| `ImpresoraLaser` | Implementa la impresión mediante tóner monocromático. |
| `ImpresoraTinta` | Implementa la impresión a color y controla el nivel mínimo de tinta. |
| `ImpresoraMatricial` | Implementa la impresión por impacto utilizando cinta. |
| `ServidorImpresion` | Registra impresoras, distribuye trabajos y consulta sus estados. |
| `Main` | Ejecuta las pruebas del sistema y muestra los resultados en consola. |

## Resultados esperados

### Estado inicial

El servidor registra las siguientes impresoras:

| Impresora | Insumo inicial | Estado |
|---|---:|---|
| HP LaserJet Pro M404 | 12% de tóner | LISTA |
| Epson EcoTank L3250 | 10% de tinta | LISTA |
| Epson LX-350 | 3% de cinta | LISTA |

### Primera impresión

Se envía el documento `Reporte_Mensual_Finanzas.pdf`.

Las tres impresoras pueden realizar el trabajo:

| Impresora | Consumo | Insumo restante | Resultado |
|---|---:|---:|---|
| HP LaserJet Pro M404 | 3% | 9% | Impresión exitosa |
| Epson EcoTank L3250 | 8% | 2% | Impresión exitosa |
| Epson LX-350 | 2% | 1% | Impresión exitosa |

### Segunda impresión

Se envía el documento `Factura_0001-00004821.txt`.

| Impresora | Insumo disponible | Resultado |
|---|---:|---|
| HP LaserJet Pro M404 | 9% | Impresión exitosa |
| Epson EcoTank L3250 | 2% | Error: nivel de tinta crítico |
| Epson LX-350 | 1% | Error: cinta desgastada |

La impresora láser consume otros 3 puntos porcentuales de tóner. Las otras dos impresoras conservan sus niveles porque no pudieron completar el trabajo.

### Estado operativo final

| Impresora | Insumo restante | Estado |
|---|---:|---|
| HP LaserJet Pro M404 | 6% de tóner | LISTA |
| Epson EcoTank L3250 | 2% de tinta | RECARGAR TINTA |
| Epson LX-350 | 1% de cinta | CAMBIAR CINTA |

**Resultado general:** se enviaron 6 trabajos de impresión: 4 exitosos y 2 fallidos.

## Conceptos de programación aplicados

- **Abstracción:** utilización de la clase abstracta `Impresora`.
- **Herencia:** creación de impresoras especializadas a partir de una clase base.
- **Polimorfismo:** el servidor trabaja con referencias de tipo `Impresora`, ejecutando la implementación correspondiente de cada dispositivo.
- **Sobrescritura de métodos:** cada subclase implementa `imprimirDocumento()` y `getEstadoOperativo()`.
- **Encapsulamiento:** utilización de atributos privados y métodos de acceso.
- **Colecciones:** utilización de `ArrayList` y `List` para administrar las impresoras.
- **Validación de datos:** comprobación del modelo y control de los niveles de insumos.
- **Excepciones:** utilización de `IllegalArgumentException` para impedir el registro de impresoras nulas.
- **Constantes:** utilización de `static final` para definir los consumos y niveles mínimos.

## Tecnologías utilizadas

- Lenguaje: Java.
- Versión mínima: Java 11.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList`, `List` y `Collections`.
- Programación orientada a objetos (POO).

## Ejecución del proyecto

<img width="981" height="518" alt="image" src="https://github.com/user-attachments/assets/859131f7-b857-48df-8882-e541b5ac083e" />

## Estructura del proyecto

```text
SistemaImpresionRed/
├── src/
│   └── SistemaImpresionRed/
│       ├── Impresora.java
│       ├── ImpresoraLaser.java
│       ├── ImpresoraTinta.java
│       ├── ImpresoraMatricial.java
│       ├── ServidorImpresion.java
│       └── Main.java
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos de herencia, abstracción y polimorfismo mediante un sistema que administra diferentes tipos de impresoras.

El ejercicio permite comprender cómo una clase abstracta define comportamientos comunes y cómo cada subclase implementa sus propias reglas de funcionamiento, mientras un servidor central administra todos los dispositivos sin necesitar conocer sus tipos concretos.
