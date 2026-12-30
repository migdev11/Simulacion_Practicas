# Práctica 7 — Estimación de π por Monte Carlo

Implementación del método de **Monte Carlo** para estimar el valor de π, con versiones en **Python** y **Java**.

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

**Práctica 7 — Estimación de π por Monte Carlo**

### Propósito principal

Estimar el valor de π mediante simulación Monte Carlo, evaluando cómo mejora la aproximación y cómo varía el tiempo de ejecución al aumentar el tamaño de muestra.

### Problema que busca resolver

El proyecto muestra una aplicación práctica de la simulación estocástica para aproximar una constante matemática conocida, comparando el resultado estimado contra el valor real de π y midiendo el error absoluto.

### Funcionalidades más importantes

- Generación de puntos aleatorios uniformes en el cuadrado $[0,1] \times [0,1]$.
- Cálculo de la estimación $\hat{\pi} = 4 \cdot N_c / N$.
- Ejecución de experimentos para múltiples tamaños de muestra.
- Reporte en consola de `N`, valor estimado, error absoluto y tiempo de ejecución.
- Generación/visualización de gráficas por tamaño de muestra.

---

## 2. Tecnologías utilizadas

| Categoría | Tecnología | Versión / Detalle |
|---|---|---|
| Lenguaje de programación | Python | 3.x |
| Lenguaje de programación | Java | JDK 8+ (compatible con el código fuente) |
| Biblioteca (Python) | matplotlib | Gráfica de puntos dentro/fuera del círculo |
| Biblioteca (Java) | Java Swing/AWT | Visualización en `JFrame` y guardado de PNG |

> No se usan frameworks externos ni base de datos.

---

## 3. Instalación

### Requisitos previos

- Python 3 y `pip`.
- JDK instalado (`javac`, `java`).
- Para Python: `matplotlib`.

### Clonación del repositorio

```bash
git clone https://github.com/migdev11/Simulacion_Practicas.git
cd Simulacion_Practicas/practica7
```

### Instalación de dependencias (Python)

```bash
python -m venv .venv
source .venv/bin/activate        # Linux/macOS
# .venv\Scripts\activate         # Windows
pip install matplotlib
```

---

## 4. Configuración del proyecto

No hay archivos `.env` ni configuración externa. Los tamaños de muestra están definidos en código:

- Python: `python/main.py` → `TAMANOS_MUESTRA = [1000, 10000, 100000, 1000000]`
- Java: `java/src/Main.java` → `TAMANOS_MUESTRA = {1000, 10000, 100000, 1000000}`

### Fórmula utilizada

- $x, y \sim U(0,1)$
- Punto dentro del cuarto de círculo si $x^2 + y^2 \le 1$
- $\hat{\pi} = 4 \cdot \frac{N_c}{N}$
- Error absoluto: $|\hat{\pi} - \pi|$

---

## 5. Uso del proyecto

### Ejecución en Python

Desde la carpeta `practica7/python/`:

```bash
python main.py
```

### Ejecución en Java

Desde la carpeta `practica7/java/src/`:

```bash
javac model/MonteCarloMath.java controller/ResultadoExperimento.java controller/ExperimentoController.java graficas/GraficarMonteCarlo.java Main.java
java Main
```

### Salida esperada

```text
N          | Pi Estimado     | Error Absoluto     | Tiempo Ejecución (ms)
------------------------------------------------------------------------
1000       | 3.1...          | 0.0...             | ...
10000      | ...             | ...                | ...
100000     | ...             | ...                | ...
1000000    | ...             | ...                | ...
```

Además se generan gráficas por tamaño de muestra en `graficas/`.

---

## 6. Estructura del proyecto

```text
practica7/
├── python/
│   ├── main.py
│   ├── model/
│   │   └── monte_carlo_math.py          # Lógica de estimación de pi
│   ├── controller/
│   │   └── experimento_controller.py    # Ejecución por tamaño de muestra
│   └── graficas/
│       └── graficar.py                  # Generación/guardado de gráficas
├── java/
│   ├── src/
│   │   ├── Main.java                    # Punto de entrada
│   │   ├── model/MonteCarloMath.java
│   │   ├── controller/ExperimentoController.java
│   │   ├── controller/ResultadoExperimento.java
│   │   └── graficas/GraficarMonteCarlo.java
│   ├── bin/                             # Clases compiladas (artefacto)
│   └── graficas/                        # PNG generados
└── Veintimilla_Miguel_APE7-1.pdf
```

### Responsabilidad de componentes principales

| Componente | Responsabilidad |
|---|---|
| `monte_carlo_math.py` / `MonteCarloMath.java` | Genera puntos aleatorios y calcula la estimación de π. |
| `experimento_controller.py` / `ExperimentoController.java` | Ejecuta la simulación para un tamaño de muestra dado. |
| `graficar.py` / `GraficarMonteCarlo.java` | Representa visualmente puntos dentro/fuera del círculo y guarda PNG. |
| `main.py` / `Main.java` | Orquesta los tamaños de muestra, imprime resultados y dispara la graficación. |

---

## 7. Información adicional

- La implementación Java abre una ventana `JFrame` por cada tamaño de muestra y también guarda el PNG (`graficas/monte_carlo_<N>.png`). En entornos sin interfaz gráfica puede fallar o requerir configuración adicional.
- La implementación Python muestra la gráfica (`plt.show`) y la guarda en `graficas/`.
- Existen archivos `.class`/`bin` en la carpeta Java; son artefactos compilados, no código fuente.
- No se encontró un README previo en esta práctica; este documento se elaboró a partir del código real.

**Evidencia:** [Veintimilla_Miguel_APE7-1.pdf](./Veintimilla_Miguel_APE7-1.pdf)
