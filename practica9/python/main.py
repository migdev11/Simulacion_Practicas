import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

from controller.simulacion import TAMANIOS, ejecutar_simulaciones
from graficas.graficador import guardar_histograma
from model.distribuciones import (
    EFICIENCIA_TEORICA,
    EFICIENCIA_TEORICA_COMPLEMENTARIA,
)

CABECERA = (f"{'N (Candidatos)':<14} | {'Aceptados':<9} | {'Rechazados':<10} | "
            f"{'Eficiencia Experimental (%)':<27} | {'Eficiencia Teórica (%)':<22}")
SEPARADOR = "-" * 94


def imprimir_tabla(resultados, eficiencia_teorica):
    print(CABECERA)
    print(SEPARADOR)
    for resultado in resultados:
        print(f"{resultado.candidatos:<14} | {resultado.aceptados:<9} | "
              f"{resultado.rechazados:<10} | {resultado.eficiencia:<27.2f} | "
              f"{eficiencia_teorica:<22.2f}")
    print(SEPARADOR)


def main():
    print("=" * 94)
    print("PRACTICA 9 - Aceptacion-rechazo de Von Neumann")
    print("f(x) = 2x | g(x) = 1 | M = 2 | R = f(X)/(M*g(X)) = X | X, U ~ U(0,1)")
    print("=" * 94)

    resultados = ejecutar_simulaciones()
    imprimir_tabla(resultados, EFICIENCIA_TEORICA)

    print("\nActividad complementaria: f(x) = 3x^2 | M = 3 | R = X^2")
    complementarios = ejecutar_simulaciones(complementaria=True)
    imprimir_tabla(complementarios, EFICIENCIA_TEORICA_COMPLEMENTARIA)

    ruta = guardar_histograma(resultados[-1].muestra)
    print(f"\nGrafica guardada en: {ruta}")
    print(f"Tamanios simulados: {', '.join(str(n) for n in TAMANIOS)}")
    print("\nFin de la practica 9.")


if __name__ == "__main__":
    main()
