import controller.Simulador;
import graficas.Graficador;
import model.Distribuciones;
import model.Resultado;

import java.util.List;
import java.util.Locale;

public class Main {
    private static final String CABECERA = String.format(Locale.US,
            "%-14s | %-9s | %-10s | %-27s | %-22s%n",
            "N (Candidatos)", "Aceptados", "Rechazados",
            "Eficiencia Experimental (%)", "Eficiencia Teórica (%)");
    private static final String SEPARADOR =
            "----------------------------------------------------------------------------------------------";

    public static void main(String[] args) {
        System.out.println("==============================================================================================");
        System.out.println("PRACTICA 9 - Aceptacion-rechazo de Von Neumann");
        System.out.println("f(x) = 2x | g(x) = 1 | M = 2 | R = f(X)/(M*g(X)) = X | X, U ~ U(0,1)");
        System.out.println("==============================================================================================");

        Simulador simulador = new Simulador();
        List<Resultado> resultados = simulador.ejecutar();
        imprimirTabla(resultados, Distribuciones.EFICIENCIA_TEORICA);

        System.out.println("\nActividad complementaria: f(x) = 3x^2 | M = 3 | R = X^2");
        imprimirTabla(simulador.ejecutar(true),
                Distribuciones.EFICIENCIA_TEORICA_COMPLEMENTARIA);

        try {
            String ruta = Graficador.guardarHistograma(resultados.get(resultados.size() - 1).muestra);
            System.out.println("\nGrafica guardada en: " + ruta);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Fin de la practica 9.");
    }

    private static void imprimirTabla(List<Resultado> resultados, double eficienciaTeorica) {
        System.out.print(CABECERA);
        System.out.println(SEPARADOR);
        for (Resultado resultado : resultados) {
            System.out.printf(Locale.US, "%-14d | %-9d | %-10d | %-27.2f | %-22.2f%n",
                    resultado.candidatos, resultado.aceptados, resultado.rechazados,
                    resultado.eficiencia, eficienciaTeorica);
        }
        System.out.println(SEPARADOR);
    }
}
