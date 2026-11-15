package graficas;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GraficarMonteCarlo extends JPanel {
    private final List<Double> xIn = new ArrayList<>();
    private final List<Double> yIn = new ArrayList<>();
    private final List<Double> xOut = new ArrayList<>();
    private final List<Double> yOut = new ArrayList<>();
    private final double piEst;
    private final double error;
    private final int n;

    public GraficarMonteCarlo(int n) {
        this.n = n;
        Random r = new Random();
        int nc = 0;
        for (int i = 0; i < n; i++) {
            double x = r.nextDouble();
            double y = r.nextDouble();
            if (x * x + y * y <= 1.0) {
                nc++;
                xIn.add(x);
                yIn.add(y);
            } else {
                xOut.add(x);
                yOut.add(y);
            }
        }
        piEst = 4.0 * nc / n;
        error = Math.abs(piEst - Math.PI);
    }

    private void dibujar(Graphics2D g2, int w, int h) {
        int radio = Math.min(w, h) / 2 - 50;
        int cx = w / 2;
        int cy = h / 2;

        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, w, h);

        g2.setColor(Color.LIGHT_GRAY);
        g2.fillRect(cx, cy - radio, radio, radio);
        g2.setColor(Color.BLACK);
        g2.drawArc(cx, cy - radio, 2 * radio, 2 * radio, 90, -90);
        g2.drawLine(cx, cy - radio, cx, cy + radio);
        g2.drawLine(cx - radio, cy, cx + radio, cy);

        g2.setColor(Color.RED);
        for (int i = 0; i < xOut.size(); i++) {
            int px = cx + (int) (xOut.get(i) * radio);
            int py = cy - (int) (yOut.get(i) * radio);
            g2.fillRect(px, py, 2, 2);
        }

        g2.setColor(Color.BLUE);
        for (int i = 0; i < xIn.size(); i++) {
            int px = cx + (int) (xIn.get(i) * radio);
            int py = cy - (int) (yIn.get(i) * radio);
            g2.fillRect(px, py, 2, 2);
        }

        g2.drawString(String.format("N=%d   \u03c0\u2248%.6f   Error=%.6f", n, piEst, error), 10, 20);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        dibujar((Graphics2D) g, getWidth(), getHeight());
    }

    public void guardarPNG(String ruta) throws IOException {
        int w = 650;
        int h = 650;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        dibujar(g2, w, h);
        g2.dispose();
        File archivo = new File(ruta);
        if (archivo.getParentFile() != null) {
            archivo.getParentFile().mkdirs();
        }
        ImageIO.write(img, "png", archivo);
        System.out.println("Grafica guardada en: " + archivo.getAbsolutePath());
    }

    public static void main(String[] args) {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 10000;
        GraficarMonteCarlo panel = new GraficarMonteCarlo(n);
        JFrame f = new JFrame("Monte Carlo Pi - Java");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(panel);
        f.setSize(650, 650);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
