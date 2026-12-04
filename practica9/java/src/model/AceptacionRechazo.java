package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class AceptacionRechazo {
    private final Random random;
    private final boolean complementaria;

    public AceptacionRechazo() {
        this(new Random(), false);
    }

    public AceptacionRechazo(boolean complementaria) {
        this(new Random(), complementaria);
    }

    public AceptacionRechazo(Random random, boolean complementaria) {
        this.random = random;
        this.complementaria = complementaria;
    }

    public Resultado generar(int candidatos) {
        if (candidatos <= 0) {
            throw new IllegalArgumentException("La cantidad de candidatos debe ser positiva");
        }

        List<Double> muestra = new ArrayList<>();
        int rechazados = 0;

        for (int i = 0; i < candidatos; i++) {
            double x = Distribuciones.LIMITE_INFERIOR
                    + random.nextDouble()
                    * (Distribuciones.LIMITE_SUPERIOR - Distribuciones.LIMITE_INFERIOR);
            double u = random.nextDouble();
            double r = complementaria
                    ? Distribuciones.ratioAceptacionComplementaria(x)
                    : Distribuciones.ratioAceptacion(x);

            if (u <= r) {
                muestra.add(x);
            } else {
                rechazados++;
            }
        }

        int aceptados = muestra.size();
        double eficiencia = 100.0 * aceptados / candidatos;
        return new Resultado(candidatos, aceptados, rechazados, eficiencia, muestra);
    }
}
