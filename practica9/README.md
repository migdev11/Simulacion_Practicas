# Práctica 9 — Método de aceptación-rechazo (Von Neumann)

Implementación del método de **aceptación-rechazo de Von Neumann** para generar muestras de distribuciones objetivo, en **Python** y **Java**.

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

**Práctica 9 — Método de aceptación-rechazo (Von Neumann)**

### Propósito principal

Simular el método de aceptación-rechazo para generar valores de una variable aleatoria con distribución objetivo, comparando la eficiencia experimental con la eficiencia teórica.

### Problema que busca resolver

El proyecto muestra cómo obtener muestras de una distribución no uniforme usando una distribución propuesta uniforme y un criterio de aceptación basado en una constante $M$.

### Funcionalidades más importantes

- Generación de muestras por aceptación-rechazo para distintos tamaños de candidatos.
- Cálculo de aceptados, rechazados y eficiencia experimental.
- Comparación con eficiencia teórica.
- Ejecución de caso principal y actividad complementaria.
- Generación de histograma de valores aceptados (caso principal).

---

## 2. Tecnologías utilizadas

| Categoría | Tecnología | Versión / Detalle |
|---|---|---|
| Lenguaje de programación | Python | 3.x |
| Lenguaje de programación | Java | JDK 8+ (compatible con el código fuente) |
| Bibliotecas (Python) | NumPy, Matplotlib | Cálculo y visualización |
| Bibliotecas (Java) | Java estándar (AWT/ImageIO) | Generación de resultados/gráfica |

> No se usan frameworks externos ni base de datos.

---

## 3. Instalación

### Requisitos previos

- Python 3 y `pip`.
- JDK instalado (`javac`, `java`).

### Clonación del repositorio

```bash
git clone https://github.com/migdev11/Simulacion_Practicas.git
cd Simulacion_Practicas/practica9
```

### Instalación de dependencias (Python)

```bash
python -m venv .venv
source .venv/bin/activate        # Linux/macOS
# .venv\Scripts\activate         # Windows
pip install numpy matplotlib
```

---

## 4. Configuración del proyecto

No hay archivos `.env` ni configuración externa. Los parámetros están definidos en código.

### Caso principal

| Parámetro | Valor |
|---|---|
| Objetivo | $f(x)=2x$, $x \in [0,1]$ |
| Propuesta | $g(x)=1$ (uniforme) |
| Constante $M$ | $2$ |
| Razón de aceptación | $R=\frac{f(X)}{M g(X)} = X$ |
| Eficiencia teórica | $100/M = 50\%$ |

### Actividad complementaria

| Parámetro | Valor |
|---|---|
| Objetivo | $f(x)=3x^2$ |
| Constante $M$ | $3$ |
| Razón de aceptación | $R=X^2$ |
| Eficiencia teórica | $100/M = 33.33\%$ |

### Tamaños de muestra

Definidos en código:

- Python: `TAMANIOS = (1000, 5000, 10000)` (`python/controller/simulacion.py`)
- Java: `TAMANIOS = {1000, 5000, 10000}` (`java/src/controller/Simulador.java`)

---

## 5. Uso del proyecto

### Ejecución en Python

Desde la carpeta `practica9/python/`:

```bash
python main.py
```

### Ejecución en Java

Desde la carpeta `practica9/java/src/`:

```bash
javac model/*.java controller/*.java graficas/*.java Main.java
java Main
```

### Salida esperada

- Tablas en consola para el caso principal y complementario con:
  - `N (Candidatos)`
  - `Aceptados`
  - `Rechazados`
  - `Eficiencia Experimental (%)`
  - `Eficiencia Teórica (%)`
- Gráfica PNG del histograma de valores aceptados (caso principal, muestra final) guardada en `graficas/`.

---

## 6. Estructura del proyecto

```text
practica9/
├── python/
│   ├── main.py
│   ├── model/
│   │   ├── distribuciones.py           # f(x), g(x), M, ratios
│   │   └── aceptacion_rechazo.py       # Generación de muestra
│   ├── controller/
│   │   └── simulacion.py               # Ejecución por tamaños de muestra
│   └── graficas/
│       └── graficador.py               # Histograma y densidad teórica
├── java/
│   ├── src/
│   │   ├── Main.java                   # Punto de entrada
│   │   ├── model/                      # Distribuciones, Resultado, AceptacionRechazo
│   │   ├── controller/Simulador.java
│   │   └── graficas/Graficador.java
│   └── out/                            # Clases compiladas (artefacto)
└── APE_ 9_Veintimilla.pdf
```

### Responsabilidad de componentes principales

| Componente | Responsabilidad |
|---|---|
| `distribuciones.py` / `Distribuciones.java` | Define funciones objetivo, propuesta, constante $M$ y eficiencia teórica. |
| `aceptacion_rechazo.py` / `AceptacionRechazo.java` | Implementa el muestreo por aceptación-rechazo. |
| `simulacion.py` / `Simulador.java` | Ejecuta simulaciones para los tamaños configurados. |
| `graficador.py` / `Graficador.java` | Genera el histograma de la muestra aceptada. |
| `main.py` / `Main.java` | Orquesta ejecución, imprime tablas y guarda gráfica. |

---

## 7. Información adicional

- La gráfica se genera con el resultado del último tamaño simulado (`N=10000` en la configuración actual).
- Existen archivos compilados (`.class`, `out/`) en la implementación Java; conviene recompilar desde `java/src` tras cambios.
- No se encontró un README previo en esta práctica; este documento se elaboró a partir del código real.

**Evidencia:** [APE_ 9_Veintimilla.pdf](./APE_%209_Veintimilla.pdf)
