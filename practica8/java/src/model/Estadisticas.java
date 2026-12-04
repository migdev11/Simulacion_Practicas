package model;

public class Estadisticas {
    public static double errorPorcentual(double teorica, double experimental) {
        return Math.abs(teorica - experimental) / teorica * 100.0;
    }
}
