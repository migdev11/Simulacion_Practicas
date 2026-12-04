package model;

import java.util.ArrayList;
import java.util.List;

public class Exponencial {
    public static List<Double> generar(List<Double> u, double lambda) {
        if (lambda <= 0) {
            throw new IllegalArgumentException("lambda debe ser mayor que cero");
        }
        List<Double> x = new ArrayList<>(u.size());
        for (double ui : u) {
            x.add(-Math.log(1.0 - ui) / lambda);
        }
        return x;
    }
}
