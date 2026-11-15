import controller.ExperimentoController;
import controller.ResultadoExperimento;
import graficas.GraficarMonteCarlo;
import javax.swing.JFrame;

public class Main {
    private static final int[] TAMANOS_MUESTRA = {1000, 10000, 100000, 1000000};

    public static void main(String[] args) throws Exception {
        ExperimentoController controlador = new ExperimentoController();
        System.out.printf("%-10s | %-15s | %-18s | %-22s%n",
                "N", "Pi Estimado", "Error Absoluto", "Tiempo Ejecución (ms)");
        System.out.println("------------------------------------------------------------------------");
        for (int n : TAMANOS_MUESTRA) {
            long inicio = System.currentTimeMillis();
            ResultadoExperimento resultado = controlador.ejecutar(n);
            long fin = System.currentTimeMillis();
            long tiempo = fin - inicio;
            System.out.printf("%-10d | %-15.10f | %-18.10f | %-22d%n",
                    resultado.n, resultado.piEstimado, resultado.errorAbsoluto, tiempo);

            GraficarMonteCarlo panel = new GraficarMonteCarlo(n);
            panel.guardarPNG("graficas/monte_carlo_" + n + ".png");

            JFrame f = new JFrame("Monte Carlo Pi - Java N=" + n);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.add(panel);
            f.setSize(650, 650);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
            Thread.sleep(1500);
            f.dispose();
        }
    }
}
