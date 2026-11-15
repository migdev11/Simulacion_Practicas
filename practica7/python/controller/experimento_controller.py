import math

from model.monte_carlo_math import MonteCarloMath


class ResultadoExperimento:
    def __init__(self, n, pi_estimado, error_absoluto):
        self.n = n
        self.pi_estimado = pi_estimado
        self.error_absoluto = error_absoluto


class ExperimentoController:
    def ejecutar(self, n):
        modelo = MonteCarloMath(n)
        pi_estimado = modelo.estimar_pi()
        error_absoluto = abs(pi_estimado - math.pi)
        return ResultadoExperimento(n, pi_estimado, error_absoluto)
