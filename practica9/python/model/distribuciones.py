LIMITE_INFERIOR = 0.0
LIMITE_SUPERIOR = 1.0

M = 2.0
EFICIENCIA_TEORICA = 100.0 / M

M_COMPLEMENTARIA = 3.0
EFICIENCIA_TEORICA_COMPLEMENTARIA = 100.0 / M_COMPLEMENTARIA


def objetivo(x):
    return 2.0 * x


def propuesta(x):
    return 1.0


def ratio_aceptacion(x):
    return objetivo(x) / (M * propuesta(x))


def objetivo_complementaria(x):
    return 3.0 * x ** 2


def ratio_aceptacion_complementaria(x):
    return objetivo_complementaria(x) / (M_COMPLEMENTARIA * propuesta(x))
