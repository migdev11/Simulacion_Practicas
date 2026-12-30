# Prácticas de Simulación

Repositorio académico (e-portafolio) de la asignatura **Simulación** (5.º ciclo, Carrera de Computación, Facultad de la Energía, las Industrias y los Recursos Naturales No Renovables — Universidad Nacional de Loja).

- **Autor:** Miguel Veintimilla (`migdev11`)
- **Repositorio:** https://github.com/migdev11/Simulacion_Practicas (debe mantenerse **público** para revisión/evaluación).
- **Alcance:** 10 prácticas (APE 1–10) con código fuente y evidencias PDF, implementadas en Python y/o Java.

## Resumen e-portafolio (rúbrica)

| Criterio | Estado observado en el repositorio | Nota de verificación |
|---|---|---|
| Orden y organización (10%) | Parcial | Carpetas `practica1`–`practica10` en minúsculas. Existen artefactos no fuente (`__pycache__`, `.class`, `bin/`, `target/`, `.venv/`, `.idea/`, `egg-info`). |
| README bien documentado (20%) | Cumplido | Este README documenta estructura, requisitos y comandos basados en archivos reales. |
| Comprobación de ejecución de APE al azar (70%) | Listo para verificación en vivo | Matriz de comandos y checklist incluidos. No se ejecutaron GUIs en esta auditoría; algunos comandos dependen de entorno gráfico/dependencias. |
| Visibilidad pública | Pendiente de confirmar en GitHub | Remoto configurado: `origin` → `https://github.com/migdev11/Simulacion_Practicas.git`. |

## Matriz de comprobación (APE 1–10)

| APE | Carpeta | Tema (inferido) | Stack | Archivo principal | Evidencia | Comando de ejecución (desde la carpeta indicada) | Estado |
|---|---|---|---|---|---|---|---|
| 1 | [`practica1/`](./practica1/) | Posibilidad de lluvia (índice climático) | Python, NumPy, Matplotlib (MVC) | `main.py` | [README](./practica1/README.md) · [PDF](./practica1/APE1_Veintimilla_Miguel.pdf) | `cd practica1 && pip install numpy matplotlib && python main.py` | Verificable (CLI/gráfica) |
| 2 | [`practica2/`](./practica2/) | Crecimiento poblacional (determinístico, discreto, estocástico, Euler) | Python, NumPy, Matplotlib | `practica2/main.py` *(subcarpeta anidada)* | [README](./practica2/README.md) · [PDF](./practica2/APE2_Veintimilla_Miguel.pdf) | `cd practica2/practica2 && pip install numpy matplotlib && python main.py` | Verificable; README interno menciona `simulador_interactivo.py` (no existe) |
| 3 | [`practica3/simul_lineas_espera/`](./practica3/simul_lineas_espera/) | Cola M/M/1 (teórico vs. simulación) | Python, SimPy, NumPy, Matplotlib | `main.py` | [README](./practica3/simul_lineas_espera/README.md) · [PDF](./practica3/Veintimilla_Miguel_APE3.pdf) | `cd practica3/simul_lineas_espera && pip install -r requirements.txt && python main.py` | Verificable (CLI + animación + PNG) |
| 4 | [`practica4/`](./practica4/) | Simulación epidemiológica SIR | Java 17, Maven | `src/main/java/sir/Main.java` | [README](./practica4/README.md) · [PDF](./practica4/APE4_Veintimilla_Miguel.docx.pdf) | `cd practica4 && java -jar target/sir-simulacion.jar` *(o compilar: `mvn -q -DskipTests package`)* | JAR presente en `target/`; `mvn` no estaba disponible en la auditoría local |
| 5 | [`practica5/`](./practica5/) | Generador Congruencial Lineal (LCG) | Python + Java (MVC) | `python/main.py` / `java/src/Main.java` | [README](./practica5/README.md) · [PDF](./practica5/APE_5_Veintimilla.pdf) | Py: `cd practica5/python && python main.py` · Java: `cd practica5/java/src && javac model/LCGModel.java view/LCGView.java controller/LCGController.java Main.java && java Main` | Verificable; Python requiere `matplotlib` |
| 6 | [`practica6/`](./practica6/) | LCG + pruebas Chi-cuadrado y KS | Python + Java (MVC) | `python/main.py` / `java/src/Main.java` | [README](./practica6/README.md) · [PDF](./practica6/APE_%206_Veintimilla.pdf) | Py: `cd practica6/python && pip install matplotlib && python main.py` · Java: `cd practica6/java/src && javac model/GeneradorLCG.java controller/PruebasEstadisticas.java view/Consola.java view/GraficadorKS.java Main.java && java Main` | Verificable (tablas + PNG KS) |
| 7 | [`practica7/`](./practica7/) | Estimación de π por Monte Carlo | Python + Java | `python/main.py` / `java/src/Main.java` | [README](./practica7/README.md) · [PDF](./practica7/Veintimilla_Miguel_APE7-1.pdf) | Py: `cd practica7/python && pip install matplotlib && python main.py` · Java: `cd practica7/java/src && javac model/MonteCarloMath.java controller/ResultadoExperimento.java controller/ExperimentoController.java graficas/GraficarMonteCarlo.java Main.java && java Main` | Riesgo en vivo: Java abre ventanas `JFrame`; Python puede mostrar gráficos |
| 8 | [`practica8/`](./practica8/) | Transformada inversa (distribución exponencial) | Python (NumPy, Matplotlib) + Java | `python/main.py` / `java/src/Main.java` | [README](./practica8/README.md) · [PDF](./practica8/APE_%208_Veintimilla.pdf) | Py: `cd practica8/python && pip install numpy matplotlib && python main.py` · Java: `cd practica8/java/src && javac model/*.java controller/*.java Main.java && java Main` | Verificable (CLI + PNG) |
| 9 | [`practica9/`](./practica9/) | Aceptación-rechazo de Von Neumann | Python (NumPy, Matplotlib) + Java | `python/main.py` / `java/src/Main.java` | [README](./practica9/README.md) · [PDF](./practica9/APE_%209_Veintimilla.pdf) | Py: `cd practica9/python && pip install numpy matplotlib && python main.py` · Java: `cd practica9/java/src && javac model/*.java controller/*.java graficas/*.java Main.java && java Main` | Verificable (CLI + PNG) |
| 10 | [`practica10/`](./practica10/) | Simulador de distribuciones de probabilidad (GUI) | Python 3.11+ (PySide6, NumPy, SciPy, Matplotlib, Pandas) | `app.py` | [README](./practica10/README.md) · [PDF](./practica10/APE10_Veintimilla_Miguel-1.pdf) | `cd practica10 && python -m venv .venv && source .venv/bin/activate && pip install -e ".[dev]" && python app.py` | Mayor riesgo en vivo: GUI + dependencias pesadas + display Qt |

## Comprobación rápida en defensa (APE al azar)

Guía para que un evaluador elija cualquier práctica y la ejecute en vivo:

1. **Seleccionar una APE al azar** (1–10) y abrir su carpeta desde la matriz.
2. **Confirmar insumos**: existe el archivo principal, el PDF/README y la dependencia declarada.
3. **Preparar entorno** (según stack):

   ```bash
   # Python (base)
   python3 -m venv .venv
   source .venv/bin/activate        # Linux/macOS
   # .venv\Scripts\Activate.ps1     # Windows PowerShell
   python -m pip install --upgrade pip
   pip install numpy matplotlib
   ```

   - APE 3: usar `practica3/simul_lineas_espera/requirements.txt`.
   - APE 10: `cd practica10 && pip install -e ".[dev]"` (incluye PySide6 y herramientas de prueba).
   - Java: JDK 17+ (`java -version`, `javac -version`). APE 4: Maven o usar el JAR existente.

4. **Ejecutar el comando de la matriz** desde el directorio indicado (varias prácticas usan rutas relativas para `graficas/` o `resultados/`).
5. **Validar resultado esperado**:
   - **CLI/tablas:** la ejecución termina sin traceback y muestra métricas/resultados en consola.
   - **Archivos:** se generan/actualizan PNG en `graficas/` o CSV en `practica4/resultados/`.
   - **APE 4 (arranque rápido):** `java -jar target/sir-simulacion.jar --help`.
   - **APE 10 (smoke test sin abrir GUI):** `cd practica10 && python -m pytest -q` (con dependencias dev instaladas).

**Recomendación de riesgo en defensa:** bajo (APE 4 JAR, 5, 6, 8, 9), medio (APE 1, 2, 3), alto (APE 7 por ventanas Java/matplotlib, APE 10 por GUI Qt y dependencias).

## Arquitectura y orden del repositorio

```text
Simulacion_Practicas/
├── README.md
├── requirements.txt                         # Volcado de entorno de sistema (no mínimo del repo)
├── practica1/                               # Python MVC: main.py, modelo/vista/controlador
├── practica2/
│   ├── README.md, APE2_*.pdf
│   └── practica2/                           # Código ejecutable real (anidado)
├── practica3/
│   └── simul_lineas_espera/                 # main.py, model/controller/view, graficas/
├── practica4/                               # Java Maven: pom.xml, src/main/java/sir/, resultados/
├── practica5/                               # Python + Java (MVC)
├── practica6/                               # Python + Java (MVC)
├── practica7/                               # Python + Java (Monte Carlo)
├── practica8/                               # Python + Java (transformada inversa)
├── practica9/                               # Python + Java (aceptación-rechazo)
└── practica10/                              # app.py, simulador/, tests/, docs/, pyproject.toml
```

- **Convención:** carpetas de práctica en minúsculas (`practica1`–`practica10`).
- **Nota de orden:** hay artefactos locales/compilados que no son código fuente (`.idea/`, `__pycache__/`, `*.pyc`, `*.class`, `bin/`, `target/`, `.venv/`, `practica10_simulador.egg-info/`). Conviene evitar incluirlos en entregas limpias.
- **Estructura atípica detectada:** `practica2` tiene el código ejecutable en `practica2/practica2/`.

## Requisitos y configuración de entornos

### Python

- Python 3 instalado. La práctica 10 declara `>=3.11` en `pyproject.toml`; el resto no fija versión en configuración.
- `pip` y `venv`.

Dependencias mínimas observadas por código:

| Práctica | Dependencias Python |
|---|---|
| 1, 2, 5, 6, 7 | `matplotlib` (`numpy` también en 1, 2) |
| 3 | `simpy`, `numpy`, `matplotlib` (`practica3/simul_lineas_espera/requirements.txt`) |
| 8, 9 | `numpy`, `matplotlib` |
| 10 | `numpy`, `scipy`, `matplotlib`, `pandas`, `PySide6-Essentials` (+ `pytest`, `ruff` en dev) |

> **Nota:** `requirements.txt` de raíz, `practica1/` y `practica2/practica2/` son idénticos y contienen paquetes de un entorno de sistema Ubuntu; no se recomiendan como instalación mínima. Usar las dependencias por práctica o los manifiestos de `practica3` y `practica10`.

### Java

- JDK 17+ (práctica 4 compila con `maven.compiler.release=17`).
- Maven 3.9+ para compilar/empaquetar práctica 4.
- Prácticas 5–9: compilación directa con `javac` desde `java/src`.

## Guía rápida de ejecución

### APE 1 — Posibilidad de lluvia
```bash
cd practica1
pip install numpy matplotlib
python main.py
```

### APE 2 — Crecimiento poblacional
```bash
cd practica2/practica2
pip install numpy matplotlib
python main.py
# Modelo individual: python deterministico.py
```

### APE 3 — Cola M/M/1
```bash
cd practica3/simul_lineas_espera
python -m venv .venv && source .venv/bin/activate
pip install -r requirements.txt
python main.py
```

### APE 4 — Simulación SIR (Java/Maven)
```bash
cd practica4
mvn -q -DskipTests package
java -jar target/sir-simulacion.jar
# Opciones: --salida resultados/resultados_java.csv | --help
```

### APE 5 — LCG
```bash
cd practica5/python && python main.py
cd ../java/src && javac model/LCGModel.java view/LCGView.java controller/LCGController.java Main.java && java Main
```

### APE 6 — LCG + Chi-cuadrado / KS
```bash
cd practica6/python && pip install matplotlib && python main.py
cd ../java/src && javac model/GeneradorLCG.java controller/PruebasEstadisticas.java view/Consola.java view/GraficadorKS.java Main.java && java Main
```

### APE 7 — Monte Carlo (π)
```bash
cd practica7/python && pip install matplotlib && python main.py
cd ../java/src && javac model/MonteCarloMath.java controller/ResultadoExperimento.java controller/ExperimentoController.java graficas/GraficarMonteCarlo.java Main.java && java Main
```

### APE 8 — Transformada inversa
```bash
cd practica8/python && pip install numpy matplotlib && python main.py
cd ../java/src && javac model/*.java controller/*.java Main.java && java Main
```

### APE 9 — Aceptación-rechazo
```bash
cd practica9/python && pip install numpy matplotlib && python main.py
cd ../java/src && javac model/*.java controller/*.java graficas/*.java Main.java && java Main
```

### APE 10 — Simulador de distribuciones (GUI)
```bash
cd practica10
python -m venv .venv
source .venv/bin/activate        # Linux/macOS
pip install -e ".[dev]"
python app.py
# Pruebas: python -m pytest -q
```

## Reproducibilidad y trazabilidad

- **Semillas/parámetros fijos:** práctica 3 usa semilla `42` y `tiempo_simulacion=10000`; práctica 5 usa semilla inicial `12345` y parámetros LCG fijos; prácticas 7–9 usan tamaños de muestra predefinidos. Ver `main`/modelo de cada práctica antes de modificar resultados.
- **Evidencias:** cada APE incluye PDF de reporte en su carpeta; la práctica 10 incluye `docs/` y pruebas automatizadas.
- **Salidas:** gráficas en carpetas `graficas/`; práctica 4 exporta CSV en `resultados/`.
- **Rutas relativas:** ejecutar desde el directorio indicado en cada comando.
- **Enlaces relativos:** la documentación enlaza a archivos/carpetas existentes en este repositorio.

## Autoría y uso académico

Trabajo académico de Miguel Veintimilla (`migdev11`) para la asignatura Simulación — UNL. La práctica 10 incluye coautores en su README (Jostin Vasquez, Gyna Yupanqui, Ismael Gonzalez, Miguel Veintimilla, Richard Cajas).

No se encontró archivo `LICENSE` en la raíz; uso previsto académico/educativo.

## Declaración de asistencia de IA

Este README fue redactado con asistencia de IA a partir de inspección local del repositorio (estructura, código, READMEs internos, `pom.xml`, `pyproject.toml`, requirements y PDFs presentes). Los comandos y la visibilidad pública del repositorio deben validarse por el autor/evaluador antes de la defensa.
