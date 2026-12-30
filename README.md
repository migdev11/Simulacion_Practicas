# Simulacion_Practicas

Repositorio académico con las prácticas de la asignatura **Simulación** (5.º ciclo, Carrera de Computación, Facultad de la Energía, las Industrias y los Recursos Naturales No Renovables — Universidad Nacional de Loja).

El proyecto reúne 10 prácticas que cubren modelos determinísticos/estocásticos, simulación de eventos discretos, generación de números pseudoaleatorios, pruebas estadísticas y métodos de Monte Carlo, implementadas principalmente en **Python** y **Java**.

## Índice de prácticas

| Práctica | Tema (según contenido del repo) | Stack | Punto de entrada / ejecución | Evidencia / doc. |
|---|---|---|---|---|
| [`practica1/`](./practica1/) | Simulación de posibilidad de lluvia (modelo por índice) | Python (NumPy, Matplotlib), MVC | `main.py` | [README](./practica1/README.md) · [PDF](./practica1/APE1_Veintimilla_Miguel.pdf) |
| [`practica2/`](./practica2/) | Crecimiento poblacional (determinístico, discreto, estocástico, continuo/Euler) | Python (NumPy, Matplotlib) | `practica2/main.py` (subcarpeta anidada) | [README](./practica2/README.md) · [PDF](./practica2/APE2_Veintimilla_Miguel.pdf) |
| [`practica3/`](./practica3/) | Simulación de líneas de espera M/M/1 (teórico vs. SimPy) | Python (SimPy, NumPy, Matplotlib) | `simul_lineas_espera/main.py` | [README](./practica3/simul_lineas_espera/README.md) · [PDF](./practica3/Veintimilla_Miguel_APE3.pdf) |
| [`practica4/`](./practica4/) | Simulación epidemiológica SIR | Java 17 + Maven (JUnit 5 en pom) | `sir.Main` / JAR `target/sir-simulacion.jar` | [PDF](./practica4/APE4_Veintimilla_Miguel.docx.pdf) |
| [`practica5/`](./practica5/) | Generador Congruencial Lineal (LCG) | Python + Java (MVC) | `python/main.py`, `java/src/Main.java` | [README](./practica5/README.md) · [PDF](./practica5/APE_5_Veintimilla.pdf) |
| [`practica6/`](./practica6/) | LCG con pruebas Chi-cuadrado y Kolmogorov-Smirnov | Python + Java (MVC) | `python/main.py`, `java/src/Main.java` | [README](./practica6/README.md) · [PDF](./practica6/APE_%206_Veintimilla.pdf) |
| [`practica7/`](./practica7/) | Estimación de π por método de Monte Carlo | Python + Java | `python/main.py`, `java/src/Main.java` | [PDF](./practica7/Veintimilla_Miguel_APE7-1.pdf) |
| [`practica8/`](./practica8/) | Transformada inversa para distribución exponencial | Python (NumPy, Matplotlib) + Java | `python/main.py`, `java/src/Main.java` | [PDF](./practica8/APE_%208_Veintimilla.pdf) |
| [`practica9/`](./practica9/) | Aceptación-rechazo de Von Neumann | Python (NumPy, Matplotlib) + Java | `python/main.py`, `java/src/Main.java` | [PDF](./practica9/APE_%209_Veintimilla.pdf) |
| [`practica10/`](./practica10/) | Simulador de distribuciones de probabilidad (GUI) | Python 3.11+ (PySide6, NumPy, SciPy, Matplotlib, Pandas) | `app.py` | [README](./practica10/README.md) · [PDF](./practica10/APE10_Veintimilla_Miguel-1.pdf) |

> Nota: las prácticas 4, 7, 8 y 9 no incluyen `README.md` propio; su descripción se infiere del código y del PDF adjunto.

## Estructura del repositorio

```text
Simulacion_Practicas/
├── README.md
├── requirements.txt                         # Volcado de entorno (ver nota de dependencias)
├── practica1/                               # Python MVC
│   ├── main.py
│   ├── modelo.py
│   ├── vista.py
│   ├── controlador.py
│   ├── README.md
│   └── APE1_Veintimilla_Miguel.pdf
├── practica2/
│   ├── README.md
│   ├── APE2_Veintimilla_Miguel.pdf
│   └── practica2/                           # Código ejecutable (subcarpeta anidada)
│       ├── main.py
│       ├── deterministico.py
│       ├── discreto.py
│       ├── estocastico.py
│       ├── modelo_continuo.py
│       └── requirements.txt
├── practica3/
│   ├── Veintimilla_Miguel_APE3.pdf
│   └── simul_lineas_espera/
│       ├── main.py
│       ├── requirements.txt
│       ├── README.md
│       ├── model/ controller/ view/
│       └── graficas/
├── practica4/                               # Java + Maven
│   ├── pom.xml
│   ├── src/main/java/sir/...
│   ├── resultados/
│   └── APE4_Veintimilla_Miguel.docx.pdf
├── practica5/                               # Python + Java
│   ├── README.md
│   ├── python/{main.py,model,view,controller,graficas}/
│   └── java/src/{Main.java,model,view,controller}/
├── practica6/                               # Python + Java
│   ├── README.md
│   ├── python/{main.py,model,controller,view,graficas}/
│   └── java/src/{Main.java,model,controller,view}/
├── practica7/                               # Python + Java
│   ├── python/{main.py,model,controller,graficas}/
│   └── java/src/{Main.java,model,controller,graficas}/
├── practica8/                               # Python + Java
│   ├── python/{main.py,model,controller,graficas}/
│   └── java/src/{Main.java,model,controller,graficas}/
├── practica9/                               # Python + Java
│   ├── python/{main.py,model,controller,graficas}/
│   └── java/src/{Main.java,model,controller,graficas}/
└── practica10/                              # Python GUI (paquete)
    ├── app.py
    ├── pyproject.toml
    ├── requirements.txt
    ├── simulador/
    ├── tests/
    ├── docs/
    └── README.md
```

Los directorios `__pycache__/`, `bin/`, `target/`, `.venv/`, `.idea/` y archivos `.class` pueden aparecer como artefactos locales/compilados; no son necesarios para entender el código fuente.

## Requisitos

### Python

- Python 3 instalado (la práctica 10 declara `>=3.11`; las demás no fijan versión en configuración).
- `pip` y `venv`.

Dependencias mínimas observadas por práctica:

| Práctica | Dependencias Python observadas |
|---|---|
| 1 | `numpy`, `matplotlib` |
| 2 | `numpy`, `matplotlib` |
| 3 | `simpy`, `numpy`, `matplotlib` (ver `simul_lineas_espera/requirements.txt`) |
| 5 | `matplotlib` |
| 6 | `matplotlib` |
| 7 | `matplotlib` |
| 8 | `numpy`, `matplotlib` |
| 9 | `numpy`, `matplotlib` |
| 10 | ver `pyproject.toml` / `requirements.txt` (`numpy`, `scipy`, `matplotlib`, `pandas`, `PySide6-Essentials`) |

> **Nota sobre `requirements.txt`:** el archivo `requirements.txt` de la raíz (y copias en `practica1/` y `practica2/practica2/`) contiene paquetes de un entorno de sistema Ubuntu y no es un listado mínimo del repositorio. Para ejecutar las prácticas, instala solo las dependencias indicadas arriba o usa el `requirements.txt`/`pyproject.toml` específico de `practica3` y `practica10`.

### Java

- JDK 17+ (la práctica 4 compila con `maven.compiler.release=17`).
- Maven 3.9+ para la práctica 4.
- Para prácticas 5–9, compilación directa con `javac`/`java` desde el directorio `java/src`.

## Configuración de entorno (recomendado)

Crear un entorno virtual por práctica (o uno general) evita conflictos de dependencias:

```bash
python3 -m venv .venv
source .venv/bin/activate        # Linux/macOS
# .venv\Scripts\Activate.ps1     # Windows PowerShell
python -m pip install --upgrade pip
```

Ejemplo para instalar dependencias comunes de las prácticas Python 1–9:

```bash
pip install numpy matplotlib scipy simpy
```

Para la práctica 10, usar su configuración de paquete:

```bash
cd practica10
pip install -e ".[dev]"          # o: pip install -r requirements.txt
```

## Guía de ejecución

Ejecuta cada práctica desde su directorio de trabajo indicado (algunas usan rutas relativas para guardar gráficas o cargar módulos).

### Práctica 1 — Posibilidad de lluvia

```bash
cd practica1
pip install numpy matplotlib
python main.py
```

### Práctica 2 — Crecimiento poblacional

```bash
cd practica2/practica2
pip install numpy matplotlib
python main.py
```

Modelo individual (ejemplo):

```bash
python deterministico.py
```

### Práctica 3 — Cola M/M/1

```bash
cd practica3/simul_lineas_espera
python -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
python main.py
```

La simulación imprime tablas en consola, anima el escenario y guarda gráficas en `graficas/`.

### Práctica 4 — Simulación SIR (Java/Maven)

```bash
cd practica4
mvn -q -DskipTests package
java -jar target/sir-simulacion.jar
```

Opciones (según `Main.java`):

```bash
java -jar target/sir-simulacion.jar --salida resultados/resultados_java.csv
java -jar target/sir-simulacion.jar --help
```

Parámetros de simulación: editar `src/main/java/sir/model/ParametrosSimulacion.java` y recompilar.

### Práctica 5 — LCG

```bash
# Python
cd practica5/python
python main.py

# Java
cd ../java/src
javac model/LCGModel.java view/LCGView.java controller/LCGController.java Main.java
java Main
```

### Práctica 6 — LCG + pruebas estadísticas

```bash
# Python
cd practica6/python
pip install matplotlib
python main.py

# Java
cd ../java/src
javac model/GeneradorLCG.java controller/PruebasEstadisticas.java view/Consola.java view/GraficadorKS.java Main.java
java Main
```

### Práctica 7 — Monte Carlo (π)

```bash
# Python
cd practica7/python
pip install matplotlib
python main.py

# Java (abre ventanas Swing y guarda PNG en graficas/)
cd ../java/src
javac model/MonteCarloMath.java controller/ResultadoExperimento.java controller/ExperimentoController.java graficas/GraficarMonteCarlo.java Main.java
java Main
```

### Práctica 8 — Transformada inversa

```bash
# Python
cd practica8/python
pip install numpy matplotlib
python main.py

# Java
cd ../java/src
javac model/*.java controller/*.java Main.java
java Main
```

### Práctica 9 — Aceptación-rechazo

```bash
# Python
cd practica9/python
pip install numpy matplotlib
python main.py

# Java
cd ../java/src
javac model/*.java controller/*.java graficas/*.java Main.java
java Main
```

### Práctica 10 — Simulador de distribuciones (GUI)

```bash
cd practica10
python -m venv .venv
source .venv/bin/activate        # Linux/macOS
# .\.venv\Scripts\Activate.ps1   # Windows PowerShell
pip install -e ".[dev]"
python app.py
```

Pruebas (desde `practica10/`):

```bash
python -m pytest -q
python -m ruff check .
python -m ruff format --check .
```

## Convenciones y reproducibilidad

- **Estructura:** la mayoría de prácticas separa lógica en `model`/`controller`/`view` (o carpetas equivalentes). Las implementaciones 5–9 incluyen versiones paralelas en Python y Java.
- **Semillas y parámetros:** algunas prácticas fijan semillas/parámetros en código para reproducibilidad (p. ej. semilla 42 en práctica 3, parámetros LCG en prácticas 5–6, tamaños de muestra en 7–9). Revisar el `main`/modelo correspondiente antes de modificar resultados.
- **Salidas:** las gráficas se guardan en carpetas `graficas/` dentro de cada práctica; la práctica 4 exporta CSV en `resultados/`.
- **Evidencias:** cada práctica incluye un PDF de entrega/reporte (`APE*.pdf`) como evidencia académica.
- **Nombres de carpetas:** el repositorio usa la convención `practicaN` (minúsculas, sin espacios).

## Autoría

- **Autor:** Miguel Veintimilla (`migdev11`)
- **Contexto:** prácticas académicas de la asignatura Simulación — Universidad Nacional de Loja.

La práctica 10 incluye en su README autores adicionales del trabajo grupal: Jostin Vasquez, Gyna Yupanqui, Ismael Gonzalez, Miguel Veintimilla y Richard Cajas.

## Uso y licencia

No se encontró un archivo `LICENSE` en la raíz del repositorio. El contenido se presenta con fines académicos y educativos; para reutilización o distribución, consultar al autor.

## Declaración de uso de IA

Este README fue redactado con asistencia de una herramienta de IA a partir del análisis del contenido real del repositorio (estructura de carpetas, código fuente, READMEs internos y archivos de configuración). Los comandos y descripciones deben validarse en el entorno local antes de usarse en entrega formal.
