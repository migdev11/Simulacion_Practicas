import os
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))

import matplotlib.pyplot as plt
import numpy as np

from model.uniformes import generar_uniformes, media_muestral, varianza_muestral
from model.exponencial import aplicar_transformada_inversa
from controller.experimento import ejecutar_experimento

N = 10000
LAMBDAS = [0.5, 1.0, 2.0]


def main():
    graficas_dir = os.path.join(os.path.dirname(os.path.abspath(__file__)), "graficas")
    os.makedirs(graficas_dir, exist_ok=True)

    print("=" * 60)
    print("PRACTICA 8 - Transformada Inversa (Distribucion Exponencial)")
    print("=" * 60)

    # 1. Generacion de uniformes N = 10000
    u = generar_uniformes(N)
    print(f"\nMuestra U(0,1) de N = {N}:")
    print(f"  Media experimental : {media_muestral(u):.6f}")
    print(f"  Varianza experimental: {varianza_muestral(u):.6f}")

    plt.figure(figsize=(10, 6))
    plt.hist(u, bins=50, range=(0, 1), density=True, alpha=0.6, color="lightgreen",
             edgecolor="black", label="Histograma empírico U")
    plt.axhline(y=1.0, color="red", linewidth=2, label=r"Densidad teórica $f(u)=1$")
    plt.title("Distribución Uniforme U(0,1)")
    plt.xlabel("u")
    plt.ylabel("Densidad")
    plt.legend()
    plt.grid(True, alpha=0.3)
    plt.tight_layout()
    ruta0 = os.path.join(graficas_dir, "histograma_uniformes.png")
    plt.savefig(ruta0, dpi=150)
    plt.close()

    # 2. Transformada inversa con lambda = 0.5
    lam = 0.5
    x = aplicar_transformada_inversa(u, lam)
    print(f"\nPrimeros 10 valores de X (lambda = {lam}):")
    for i in range(10):
        print(f"  X[{i}] = {x[i]:.6f}")
    print(f"  Cantidad total de datos: {len(x)}")

    # 3. Comparacion de medidas estadisticas para tres tasas
    print("\n" + "=" * 125)
    print(f"{'λ':<6} | {'Media teórica':<15} | {'Media experimental':<19} | "
          f"{'Varianza teórica':<17} | {'Varianza experimental':<22} | "
          f"{'Error % Media':<14} | {'Error % Varianza':<16}")
    print("-" * 125)
    resultados = []
    for l in LAMBDAS:
        res = ejecutar_experimento(l, u)
        resultados.append(res)
        print(f"{l:<6} | {res['media_teorica']:<15.6f} | {res['media_exp']:<19.6f} | "
              f"{res['varianza_teorica']:<17.6f} | {res['varianza_exp']:<22.6f} | "
              f"{res['error_media']:<14.4f} | {res['error_varianza']:<16.4f}")
    print("=" * 125)

    # 4. Histograma empírico vs densidad teorica (lambda = 0.5)
    x05 = resultados[0]["datos"]
    plt.figure(figsize=(10, 6))
    plt.hist(x05, bins=50, density=True, alpha=0.6, color="skyblue",
             edgecolor="black", label="Histograma empírico")
    t = np.linspace(0, max(x05), 1000)
    plt.plot(t, 0.5 * np.exp(-0.5 * t), "r-", linewidth=2,
             label=r"Densidad teórica $f(x)=\lambda e^{-\lambda x}$")
    plt.title("Distribucion Exponencial (λ = 0.5) - Transformada Inversa")
    plt.xlabel("x")
    plt.ylabel("Densidad")
    plt.legend()
    plt.grid(True, alpha=0.3)
    plt.tight_layout()
    ruta1 = os.path.join(graficas_dir, "transformada_inversa_0.5.png")
    plt.savefig(ruta1, dpi=150)
    plt.close()

    # 5. Comparativa de histograms y curvas para lambda en {0.5, 1.0, 2.0}
    plt.figure(figsize=(10, 6))
    t = np.linspace(0, 10, 1000)
    colores = ["blue", "green", "red"]
    for l, c, res in zip(LAMBDAS, colores, resultados):
        plt.hist(res["datos"], bins=50, range=(0, 10), density=True, alpha=0.25,
                 color=c, edgecolor=c, label=f"Histograma λ = {l}")
        plt.plot(t, l * np.exp(-l * t), color=c, linewidth=2,
                 label=f"Densidad teórica λ = {l}")
    plt.title("Comparativa de distribuciones exponenciales al modificar λ")
    plt.xlabel("x")
    plt.ylabel("Densidad f(x)")
    plt.legend(fontsize=8)
    plt.grid(True, alpha=0.3)
    plt.tight_layout()
    ruta2 = os.path.join(graficas_dir, "comparativa_lambdas.png")
    plt.savefig(ruta2, dpi=150)
    plt.close()

    print("\nGraficas guardadas en:")
    for ruta in (ruta0, ruta1, ruta2):
        print(f"  {ruta}")
    print("\nFin de la practica 8.")


if __name__ == "__main__":
    main()
