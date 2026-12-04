from model.aceptacion_rechazo import generar_muestra

TAMANIOS = (1000, 5000, 10000)


def ejecutar_simulaciones(semilla=None, complementaria=False):
    resultados = []
    for indice, candidatos in enumerate(TAMANIOS):
        semilla_iteracion = None if semilla is None else semilla + indice
        resultados.append(generar_muestra(candidatos, semilla_iteracion, complementaria))
    return resultados
