# Práctica 8 — Transformada inversa (Distribución Exponencial)

Implementación del método de la **transformada inversa** para generar variables aleatorias con distribución exponencial, en **Python** y **Java**.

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

**Práctica 8 — Transformada inversa (Distribución Exponencial)**

### Propósito principal

Generar variables aleatorias exponenciales a partir de una muestra uniforme $U(0,1)$ usando la transformada inversa, y validar los resultados comparando medidas teóricas y experimentales.

### Problema que busca resolver

La práctica demuestra cómo transformar números uniformes en valores que siguen una distribución exponencial con tasa $\lambda$, permitiendo observar el efecto del parámetro $\lambda$ sobre la forma de la distribución.

### Funcionalidades más importantes

- Generación de muestra uniforme $U(0,1)$ con $N = 10000$.
- Cálculo de media y varianza experimental de la muestra uniforme.
- Transformación inversa para obtener variables exponenciales.
- Comparación teórica vs. experimental para $\lambda \in \{0.5, 1.0, 2.0\}$.
- Cálculo de error porcentual de media y varianza.
- Generación de histogramas y curvas de densidad teórica en PNG.

---

## 2. Tecnologías utilizadas

| Categoría | Tecnología | Versión / Detalle |
|---|---|---|
| Lenguaje de programación | Python | 3.x |
| Lenguaje de programación | Java | JDK 8+ (compatible con el código fuente) |
| Bibliotecas (Python) | NumPy, Matplotlib | Cálculo numérico y gráficas |
| Bibliotecas (Java) | Java estándar (AWT/ImageIO) | Generación de gráficos PNG |

> No se usan frameworks externos ni base de datos.

---

## 3. Instalación

### Requisitos previos

- Python 3 y `pip`.
- JDK instalado (`javac`, `java`).

### Clonación del repositorio

```bash
git clone https://github.com/migdev11/Simulacion_Practicas.git
cd Simulacion_Practicas/practica8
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

No hay archivos `.env` ni configuración externa. Los parámetros están definidos en código:

| Parámetro | Valor | Ubicación |
|---|---|---|
| Tamaño de muestra `N` | `10000` | `python/main.py`, `java/src/Main.java` |
| Tasas evaluadas | `0.5, 1.0, 2.0` | `python/main.py`, `java/src/Main.java` |

### Fórmula implementada

Transformada inversa para exponencial:

$$
X = -\frac{1}{\lambda}\ln(1-U), \quad U \sim U(0,1)
$$

---

## 5. Uso del proyecto

### Ejecución en Python

Desde la carpeta `practica8/python/`:

```bash
python main.py
```

### Ejecución en Java

Desde la carpeta `practica8/java/src/`:

```bash
javac model/*.java controller/*.java Main.java
java Main
```

### Salida esperada

En consola:
- Media y varianza experimental de la muestra uniforme.
- Primeros 10 valores de $X$ para $\lambda = 0.5$.
- Tabla comparativa por $\lambda$ (media/varianza teórica y experimental, error %).

Gráficas generadas:
- `histograma_uniformes.png`
- `transformada_inversa_0.5.png`
- `comparativa_lambdas.png`

---

## 6. Estructura del proyecto

```text
practica8/
├── python/
│   ├── main.py
│   ├── model/
│   │   ├── uniformes.py                # Generación de uniformes y estadísticas base
│   │   ├── exponencial.py              # Transformada inversa
│   │   └── estadisticas.py
│   ├── controller/
│   │   └── experimento.py              # Ejecución de experimentos por lambda
│   └── graficas/                       # PNG generados
├── java/
│   ├── src/
│   │   ├── Main.java                   # Punto de entrada
│   │   ├── model/                      # Uniformes, Exponencial, Estadísticas
│   │   ├── controller/                 # Experimento y graficación
│   │   └── graficas/                   # PNG generados
│   ├── out/                            # Clases compiladas (artefacto)
│   └── java.iml
└── APE_ 8_Veintimilla.pdf
```

### Responsabilidad de componentes principales

| Componente | Responsabilidad |
|---|---|
| `uniformes.py` / `Uniformes.java` | Generación y estadísticas básicas de la muestra uniforme. |
| `exponencial.py` / `Exponencial.java` | Aplica la transformada inversa para obtener valores exponenciales. |
| `experimento.py` / `Experimento.java` | Calcula métricas teóricas/experimentales por $\lambda$. |
| `main.py` / `Main.java` | Orquesta la ejecución, imprime tablas y genera gráficas. |

---

## 7. Información adicional

- La carpeta de salida de gráficas en Java está definida como `java/src/graficas` dentro de `Main.java`.
- Existen artefactos compilados (`.class`, `out/`) que no son necesarios para revisar el código fuente.
- No se encontró un README previo en esta práctica; este documento se elaboró a partir del código real.

**Evidencia:** [APE_ 8_Veintimilla.pdf](./APE_%208_Veintimilla.pdf)
