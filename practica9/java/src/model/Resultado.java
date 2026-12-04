package model;

import java.util.List;

public final class Resultado {
    public final int candidatos;
    public final int aceptados;
    public final int rechazados;
    public final double eficiencia;
    public final List<Double> muestra;

    public Resultado(int candidatos, int aceptados, int rechazados,
                     double eficiencia, List<Double> muestra) {
        this.candidatos = candidatos;
        this.aceptados = aceptados;
        this.rechazados = rechazados;
        this.eficiencia = eficiencia;
        this.muestra = muestra;
    }
}
