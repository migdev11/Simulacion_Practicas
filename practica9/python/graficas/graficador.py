import os

import matplotlib

matplotlib.use("Agg")

import matplotlib.pyplot as plt
import numpy as np

from model.distribuciones import LIMITE_INFERIOR, LIMITE_SUPERIOR, objetivo

DIRECTORIO = os.path.dirname(os.path.abspath(__file__))
NOMBRE_ARCHIVO = "aceptacion_rechazo_10000.png"


def guardar_histograma(muestra):
    os.makedirs(DIRECTORIO, exist_ok=True)
    ruta = os.path.join(DIRECTORIO, NOMBRE_ARCHIVO)

    x = np.linspace(LIMITE_INFERIOR, LIMITE_SUPERIOR, 1000)

    plt.figure(figsize=(10, 6))
    plt.hist(
        muestra,
        bins=50,
        range=(LIMITE_INFERIOR, LIMITE_SUPERIOR),
        density=True,
        alpha=0.6,
        color="lightgreen",
        edgecolor="black",
        label="Valores aceptados",
    )
    plt.plot(x, objetivo(x), color="red", linewidth=2,
             label=r"Densidad teórica $f(x)=2x$")
    plt.title("Aceptación-rechazo de Von Neumann (N = 10000 candidatos)")
    plt.xlabel("x")
    plt.ylabel("Densidad")
    plt.legend()
    plt.grid(True, alpha=0.3)
    plt.tight_layout()
    plt.savefig(ruta, dpi=150)
    plt.close()

    return ruta
