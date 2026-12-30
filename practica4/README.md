# Práctica 4 — Simulación epidemiológica SIR

Implementación en **Java (Maven)** de una simulación discreta del modelo epidemiológico **SIR** (Susceptibles, Infectados, Recuperados), con exportación de resultados a CSV.

---

## Tabla de contenidos

1. [Descripción del proyecto](#1-descripción-del-proyecto)
2. [Tecnologías utilizadas](#2-tecnologías-utilizadas)
3. [Instalación](#3-instalación)
4. [Configuración del proyecto](#4-configuración-del-proyecto)
5. [Uso del proyecto](#5-uso-del-proyecto)
6. [Estructura del proyecto](#6-estructura-del-proyecto)
7. [Información adicional](#7-información-adicional)

---

## 1. Descripción del proyecto

### Nombre del proyecto

**Práctica 4 — Simulación epidemiológica SIR**

### Propósito principal

Simular la evolución de una enfermedad en una población cerrada mediante el modelo SIR, registrando por cada paso de tiempo la cantidad de individuos susceptibles, infectados y recuperados.

### Problema que busca resolver

Permite observar cómo cambian los compartimentos S, I y R a lo largo del tiempo a partir de parámetros configurables (población, infectados iniciales, probabilidad de contagio, probabilidad de recuperación y semilla), generando una salida reproducible para análisis posterior.

### Funcionalidades más importantes

- Simulación discreta paso a paso del modelo SIR con motor en Java.
- Validación de parámetros de entrada (`ParametrosSimulacion`).
- Generación de historial de simulación (`RegistroPaso` / `ResultadoSimulacion`).
- Exportación de resultados a archivo CSV.
- Resumen en consola con estado final, pico de infectados y tiempo de cálculo.
- Interfaz por línea de comandos con opciones `--salida` y `--help`.

---

## 2. Tecnologías utilizadas

| Categoría | Tecnología | Versión / Detalle |
|---|---|---|
| Lenguaje de programación | Java | 17 (`maven.compiler.release=17`) |
| Gestor de construcción | Maven | `pom.xml` (sin Maven Wrapper) |
| Pruebas | JUnit Jupiter | 6.0.3 (scope `test`) |
| Salida de datos | CSV | Exportación mediante `ExportadorCSV` |

> No se utilizan frameworks web ni base de datos. El proyecto es una aplicación de consola.

---

## 3. Instalación

### Requisitos previos

- JDK 17 o superior.
- Maven 3.9+ para compilar.
- Alternativa: usar el JAR ya generado en `target/sir-simulacion.jar` (si está disponible en el repositorio).

### Clonación del repositorio

El proyecto se encuentra en el directorio `practica4/` del repositorio:

```bash
git clone https://github.com/migdev11/Simulacion_Practicas.git
cd Simulacion_Practicas/practica4
```

### Compilación

```bash
mvn -q -DskipTests package
```

Esto genera el archivo:

```text
target/sir-simulacion.jar
```

---

## 4. Configuración del proyecto

El proyecto no usa variables de entorno ni archivos `.env`. Los parámetros de simulación están definidos en:

`src/main/java/sir/model/ParametrosSimulacion.java`

### Parámetros predeterminados

| Parámetro | Valor | Descripción |
|---|---:|---|
| `POBLACION` | `100` | Tamaño total de la población |
| `INFECTADOS_INICIALES` | `5` | Infectados al inicio |
| `BETA` | `0.30` | Probabilidad de contagio |
| `GAMMA` | `0.10` | Probabilidad de recuperación |
| `TIEMPO_SIMULACION` | `100` | Número de pasos de simulación |
| `SEMILLA` | `42L` | Semilla del generador aleatorio |

> Si se modifican estos valores, se debe recompilar el proyecto para que el JAR refleje los cambios.

---

## 5. Uso del proyecto

### Ejecución

Desde la carpeta `practica4/`:

```bash
java -jar target/sir-simulacion.jar
```

### Opciones de línea de comandos

```bash
java -jar target/sir-simulacion.jar --salida resultados/resultados_java.csv
java -jar target/sir-simulacion.jar --help
```

- `--salida <ruta>`: define la ruta del CSV de salida (por defecto `resultados/resultados_java.csv`).
- `--help`: muestra ayuda y no ejecuta la simulación.

### Salida esperada (resumen)

```text
Simulación SIR completada.
Población=100, infectados iniciales=5, beta=0.3, gamma=0.1, semilla=42
Pasos=100, registros=101
Final: S=..., I=..., R=...
Máximo de infectados=..., primer instante=...
Tiempo de cálculo=... ns
CSV: .../resultados/resultados_java.csv
```

---

## 6. Estructura del proyecto

```text
practica4/
├── pom.xml
├── src/
│   └── main/java/sir/
│       ├── Main.java                        # Punto de entrada y lectura de argumentos
│       ├── controller/
│       │   ├── SimulacionController.java     # Orquesta ejecución y exportación
│       │   └── ExportadorCSV.java            # Escritura de resultados en CSV
│       ├── model/
│       │   ├── ParametrosSimulacion.java     # Parámetros y validaciones
│       │   ├── EstadoSalud.java              # Estados del modelo SIR
│       │   ├── Individuo.java                # Representación de individuo
│       │   ├── Poblacion.java                # Colección/población simulada
│       │   ├── RegistroPaso.java             # Estado por paso de tiempo
│       │   └── ResultadoSimulacion.java      # Resultado final de la corrida
│       ├── random/
│       │   ├── GeneradorAleatorio.java      # Contrato de generador
│       │   └── GeneradorJava.java            # Implementación con semilla
│       └── simulation/
│           └── MotorSimulacionSIR.java      # Lógica principal de simulación
├── resultados/                               # CSV de salida (ejemplos)
├── target/                                   # Artefactos compilados (si existen)
└── APE4_Veintimilla_Miguel.docx.pdf          # Evidencia/reporte
```

### Responsabilidad de componentes principales

| Componente | Responsabilidad |
|---|---|
| `Main.java` | Parsea argumentos CLI, ejecuta la simulación y muestra el resumen. |
| `SimulacionController.java` | Coordina el motor de simulación y el exportador CSV. |
| `MotorSimulacionSIR.java` | Ejecuta la lógica de transición S/I/R por paso de tiempo. |
| `ParametrosSimulacion.java` | Define y valida los parámetros de la simulación. |
| `ExportadorCSV.java` | Genera el archivo CSV con el historial. |

---

## 7. Información adicional

- El comando `--help` no ejecuta la simulación ni crea archivos.
- Las salidas CSV existentes se sobrescriben al ejecutar.
- La carpeta `target/` y archivos compilados no son necesarios para entender el código fuente.
- No se encontró un README previo en esta práctica; este documento se elaboró a partir del código y configuración reales del directorio.

**Evidencia:** [APE4_Veintimilla_Miguel.docx.pdf](./APE4_Veintimilla_Miguel.docx.pdf)
