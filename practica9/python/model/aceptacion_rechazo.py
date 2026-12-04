from dataclasses import dataclass

import numpy as np

from model.distribuciones import (
    LIMITE_INFERIOR,
    LIMITE_SUPERIOR,
    ratio_aceptacion,
    ratio_aceptacion_complementaria,
)


@dataclass
class Resultado:
    candidatos: int
    aceptados: int
    rechazados: int
    eficiencia: float
    muestra: np.ndarray


def generar_muestra(candidatos, semilla=None, complementaria=False):
    if candidatos <= 0:
        raise ValueError("La cantidad de candidatos debe ser positiva")

    rng = np.random.default_rng(semilla)
    x = rng.uniform(LIMITE_INFERIOR, LIMITE_SUPERIOR, candidatos)
    u = rng.random(candidatos)
    r = ratio_aceptacion_complementaria(x) if complementaria else ratio_aceptacion(x)

    muestra = x[u <= r]
    aceptados = int(muestra.size)

    return Resultado(
        candidatos=candidatos,
        aceptados=aceptados,
        rechazados=candidatos - aceptados,
        eficiencia=100.0 * aceptados / candidatos,
        muestra=muestra,
    )
