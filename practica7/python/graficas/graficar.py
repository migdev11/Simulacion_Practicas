import os
import random
import math
import matplotlib.pyplot as plt


def graficar_monte_carlo(n, carpeta='graficas', guardar=True, mostrar=True):
    x_in, y_in = [], []
    x_out, y_out = [], []
    nc = 0
    rnd = random.random
    for _ in range(n):
        x = rnd()
        y = rnd()
        if x * x + y * y <= 1.0:
            nc += 1
            x_in.append(x)
            y_in.append(y)
        else:
            x_out.append(x)
            y_out.append(y)

    pi_estimado = 4.0 * (nc / n)
    error = abs(pi_estimado - math.pi)

    fig, ax = plt.subplots(figsize=(6, 6))
    ax.scatter(x_out, y_out, s=1, c='red', alpha=0.3, label='Fuera')
    ax.scatter(x_in, y_in, s=1, c='blue', alpha=0.3, label='Dentro')
    t = [i / 1000 for i in range(1001)]
    ax.plot(t, [math.sqrt(1 - xx * xx) for xx in t], 'k-', lw=2, label='Cuarto c\u00edrculo')
    ax.plot([0, 1], [1, 1], 'k-')
    ax.plot([1, 1], [0, 1], 'k-')
    ax.set_aspect('equal')
    ax.set_title(f'Monte Carlo N={n}\n\u03c0 \u2248 {pi_estimado:.6f} | Error = {error:.6f}')
    ax.legend()
    plt.tight_layout()

    if guardar:
        os.makedirs(carpeta, exist_ok=True)
        ruta = os.path.join(carpeta, f'monte_carlo_{n}.png')
        fig.savefig(ruta, dpi=150)
        print(f"Grafica guardada en: {ruta}")

    if mostrar:
        plt.show(block=False)
        plt.pause(2)
        plt.close(fig)
    else:
        plt.close(fig)
    return pi_estimado, error


if __name__ == "__main__":
    graficar_monte_carlo(10000)
