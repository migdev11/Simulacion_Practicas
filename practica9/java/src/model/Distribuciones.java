package model;

public final class Distribuciones {
    public static final double LIMITE_INFERIOR = 0.0;
    public static final double LIMITE_SUPERIOR = 1.0;

    public static final double M = 2.0;
    public static final double EFICIENCIA_TEORICA = 100.0 / M;

    public static final double M_COMPLEMENTARIA = 3.0;
    public static final double EFICIENCIA_TEORICA_COMPLEMENTARIA = 100.0 / M_COMPLEMENTARIA;

    private Distribuciones() {
    }

    public static double objetivo(double x) {
        return 2.0 * x;
    }

    public static double propuesta(double x) {
        return 1.0;
    }

    public static double ratioAceptacion(double x) {
        return objetivo(x) / (M * propuesta(x));
    }

    public static double objetivoComplementaria(double x) {
        return 3.0 * x * x;
    }

    public static double ratioAceptacionComplementaria(double x) {
        return objetivoComplementaria(x) / (M_COMPLEMENTARIA * propuesta(x));
    }
}
