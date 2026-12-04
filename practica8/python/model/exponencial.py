import math

from .uniformes import generar_uniformes


def aplicar_transformada_inversa(u, lam):
    if lam <= 0:
        raise ValueError("lambda debe ser mayor que cero")
    return [-math.log(1 - ui) / lam for ui in u]


def generar_exponenciales(n, lam, semilla=None):
    return aplicar_transformada_inversa(generar_uniformes(n, semilla), lam)
