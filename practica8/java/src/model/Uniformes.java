package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Uniformes {
    private final Random random;

    public Uniformes() {
        this.random = new Random();
    }

    public Uniformes(long semilla) {
        this.random = new Random(semilla);
    }

    public List<Double> generar(int n) {
        List<Double> u = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            u.add(random.nextDouble());
        }
        return u;
    }

    public static double media(List<Double> datos) {
        double s = 0.0;
        for (double d : datos) s += d;
        return s / datos.size();
    }

    public static double varianza(List<Double> datos) {
        int n = datos.size();
        double m = media(datos);
        double s = 0.0;
        for (double d : datos) s += (d - m) * (d - m);
        return s / (n - 1);
    }
}
