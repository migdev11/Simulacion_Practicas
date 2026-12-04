import random


def generar_uniformes(n, semilla=None):
    if semilla is not None:
        random.seed(semilla)
    return [random.random() for _ in range(n)]


def media_muestral(datos):
    return sum(datos) / len(datos)


def varianza_muestral(datos):
    n = len(datos)
    m = media_muestral(datos)
    return sum((x - m) ** 2 for x in datos) / (n - 1)
