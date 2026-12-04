import controller.Experimento;
import controller.Graficas;
import model.Exponencial;
import model.Uniformes;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int N = 10000;
        double[] lambdas = {0.5, 1.0, 2.0};
        String graficasDir = "java/src/graficas";
        new File(graficasDir).mkdirs();

        System.out.println("============================================================");
        System.out.println("PRACTICA 8 - Transformada Inversa (Distribucion Exponencial)");
        System.out.println("============================================================");

        // 1. Generacion de uniformes N = 10000
        Uniformes uni = new Uniformes();
        List<Double> u = uni.generar(N);
        System.out.println("\nMuestra U(0,1) de N = " + N + ":");
        System.out.printf("  Media experimental     : %.6f%n", Uniformes.media(u));
        System.out.printf("  Varianza experimental  : %.6f%n", Uniformes.varianza(u));

        // 2. Transformada inversa con lambda = 0.5
        double lam = 0.5;
        List<Double> x = Exponencial.generar(u, lam);
        System.out.println("\nPrimeros 10 valores de X (lambda = " + lam + "):");
        for (int i = 0; i < 10; i++) {
            System.out.printf("  X[%d] = %.6f%n", i, x.get(i));
        }
        System.out.println("  Cantidad total de datos: " + x.size());

        // 3. Comparacion de medidas estadisticas para tres tasas
        System.out.println();
        System.out.printf("%-6s | %-16s | %-19s | %-17s | %-22s | %-14s | %-16s%n",
                "λ", "Media teórica", "Media experimental",
                "Varianza teórica", "Varianza experimental", "Error % Media", "Error % Varianza");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        Experimento.Resultado[] res = new Experimento.Resultado[lambdas.length];
        List<List<Double>> muestras = new ArrayList<>();
        for (int i = 0; i < lambdas.length; i++) {
            res[i] = Experimento.ejecutar(u, lambdas[i]);
            muestras.add(res[i].datos);
            System.out.printf("%-6.1f | %-16.6f | %-19.6f | %-17.6f | %-22.6f | %-14.4f | %-16.4f%n",
                    res[i].lambda, res[i].mediaTeorica, res[i].mediaExp,
                    res[i].varianzaTeorica, res[i].varianzaExp,
                    res[i].errorMedia, res[i].errorVarianza);
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        // 4. Graficas
        try {
            Graficas.guardarHistogramaUniformes(u,
                    graficasDir + "/histograma_uniformes.png", 800, 600);
            Graficas.guardarHistograma(res[0].datos, 0.5,
                    graficasDir + "/transformada_inversa_0.5.png", 800, 600);
            Graficas.guardarComparativa(lambdas, muestras,
                    graficasDir + "/comparativa_lambdas.png", 800, 600);
            System.out.println("\nGraficas guardadas en:");
            System.out.println("  " + graficasDir + "/histograma_uniformes.png");
            System.out.println("  " + graficasDir + "/transformada_inversa_0.5.png");
            System.out.println("  " + graficasDir + "/comparativa_lambdas.png");
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("\nFin de la practica 8.");
    }
}
