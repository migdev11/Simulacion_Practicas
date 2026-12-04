package controller;

import model.Estadisticas;
import model.Exponencial;
import model.Uniformes;

import java.util.List;

public class Experimento {
    public static Resultado ejecutar(List<Double> u, double lambda) {
        List<Double> x = Exponencial.generar(u, lambda);

        double mediaTeorica = 1.0 / lambda;
        double varianzaTeorica = 1.0 / (lambda * lambda);
        double mediaExp = Uniformes.media(x);
        double varianzaExp = Uniformes.varianza(x);

        return new Resultado(lambda, mediaTeorica, mediaExp,
                varianzaTeorica, varianzaExp,
                Estadisticas.errorPorcentual(mediaTeorica, mediaExp),
                Estadisticas.errorPorcentual(varianzaTeorica, varianzaExp), x);
    }

    public static class Resultado {
        public final double lambda;
        public final double mediaTeorica;
        public final double mediaExp;
        public final double varianzaTeorica;
        public final double varianzaExp;
        public final double errorMedia;
        public final double errorVarianza;
        public final List<Double> datos;

        public Resultado(double lambda, double mediaTeorica, double mediaExp,
                         double varianzaTeorica, double varianzaExp,
                         double errorMedia, double errorVarianza, List<Double> datos) {
            this.lambda = lambda;
            this.mediaTeorica = mediaTeorica;
            this.mediaExp = mediaExp;
            this.varianzaTeorica = varianzaTeorica;
            this.varianzaExp = varianzaExp;
            this.errorMedia = errorMedia;
            this.errorVarianza = errorVarianza;
            this.datos = datos;
        }
    }
}
