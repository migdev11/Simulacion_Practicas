import time

from controller.experimento_controller import ExperimentoController
from graficas.graficar import graficar_monte_carlo

TAMANOS_MUESTRA = [1000, 10000, 100000, 1000000]


def main():
    controlador = ExperimentoController()
    print(f"{'N':<10} | {'Pi Estimado':<15} | {'Error Absoluto':<18} | {'Tiempo Ejecución (ms)':<22}")
    print("-" * 74)
    for n in TAMANOS_MUESTRA:
        inicio = time.time() * 1000
        resultado = controlador.ejecutar(n)
        fin = time.time() * 1000
        tiempo = fin - inicio
        print(f"{resultado.n:<10} | {resultado.pi_estimado:<15.10f} | {resultado.error_absoluto:<18.10f} | {tiempo:<22.4f}")
        graficar_monte_carlo(n, carpeta='graficas', guardar=True, mostrar=True)


if __name__ == "__main__":
    main()
