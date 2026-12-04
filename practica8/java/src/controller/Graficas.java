package controller;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.imageio.ImageIO;

public class Graficas {
    public static void guardarHistogramaUniformes(List<Double> datos, String ruta,
                                                  int ancho, int alto) throws IOException {
        BufferedImage img = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, alto);

        int margenIzq = 80, margenDer = 40, margenSup = 40, margenInf = 80;
        int areaW = ancho - margenIzq - margenDer;
        int areaH = alto - margenSup - margenInf;

        int bins = 50;
        int[] conteos = new int[bins];
        for (double d : datos) {
            int idx = (int) (d * bins);
            if (idx >= bins) idx = bins - 1;
            if (idx < 0) idx = 0;
            conteos[idx]++;
        }
        int maxConteo = 0;
        for (int c : conteos) if (c > maxConteo) maxConteo = c;
        if (maxConteo == 0) maxConteo = 1;

        g.setColor(Color.BLACK);
        g.drawLine(margenIzq, alto - margenInf, margenIzq, margenSup);
        g.drawLine(margenIzq, alto - margenInf, ancho - margenDer, alto - margenInf);
        g.drawString("0.0", margenIzq - 10, alto - margenInf + 20);
        g.drawString("0.5", margenIzq + areaW / 2 - 10, alto - margenInf + 20);
        g.drawString("1.0", ancho - margenDer - 15, alto - margenInf + 20);
        g.drawString("u", ancho - margenDer - 10, margenInf - 10);
        g.drawString("Frecuencia", 10, margenSup - 10);

        g.setColor(new Color(144, 238, 144));
        for (int i = 0; i < bins; i++) {
            int bx = margenIzq + (int) (i * areaW / (double) bins);
            int bw = Math.max(1, areaW / bins);
            int by = alto - margenInf - (int) (conteos[i] * areaH / (double) maxConteo);
            int bh = alto - margenInf - by;
            g.fillRect(bx, by, bw, bh);
            g.setColor(Color.BLACK);
            g.drawRect(bx, by, bw, bh);
            g.setColor(new Color(144, 238, 144));
        }

        int yRef = alto - margenInf - (int) ((datos.size() / (double) bins) * areaH / maxConteo);
        g.setColor(Color.RED);
        for (int x = margenIzq; x < ancho - margenDer; x += 12) {
            g.drawLine(x, yRef, Math.min(x + 6, ancho - margenDer), yRef);
        }

        g.setColor(Color.BLACK);
        g.drawString("Histograma de U(0,1)", margenIzq, margenSup - 5);
        g.setColor(Color.RED);
        g.drawString("Densidad teórica f(u) = 1", margenIzq, margenSup + 15);

        g.dispose();
        File f = new File(ruta);
        f.getParentFile().mkdirs();
        ImageIO.write(img, "png", f);
    }

    public static void guardarHistograma(List<Double> datos, double lambda,
                                         String ruta, int ancho, int alto) throws IOException {
        BufferedImage img = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, alto);

        int margenIzq = 80, margenDer = 40, margenSup = 40, margenInf = 80;
        int areaW = ancho - margenIzq - margenDer;
        int areaH = alto - margenSup - margenInf;

        double min = datos.stream().mapToDouble(d -> d).min().orElse(0.0);
        double max = datos.stream().mapToDouble(d -> d).max().orElse(1.0);
        if (max <= min) max = min + 1.0;

        int bins = 50;
        int[] conteos = new int[bins];
        double binW = (max - min) / bins;
        for (double d : datos) {
            int idx = (int) ((d - min) / binW);
            if (idx >= bins) idx = bins - 1;
            if (idx < 0) idx = 0;
            conteos[idx]++;
        }
        int maxConteo = 0;
        for (int c : conteos) if (c > maxConteo) maxConteo = c;
        if (maxConteo == 0) maxConteo = 1;

        g.setColor(Color.BLACK);
        g.drawLine(margenIzq, alto - margenInf, margenIzq, margenSup);
        g.drawLine(margenIzq, alto - margenInf, ancho - margenDer, alto - margenInf);
        g.drawString("x", ancho - margenDer - 10, alto - margenInf + 25);
        g.drawString("Frecuencia", 10, margenSup - 10);

        g.setColor(new Color(135, 206, 235));
        for (int i = 0; i < bins; i++) {
            int bx = margenIzq + (int) (i * areaW / (double) bins);
            int bw = Math.max(1, areaW / bins);
            int by = alto - margenInf - (int) (conteos[i] * areaH / (double) maxConteo);
            int bh = alto - margenInf - by;
            g.fillRect(bx, by, bw, bh);
            g.setColor(Color.BLACK);
            g.drawRect(bx, by, bw, bh);
            g.setColor(new Color(135, 206, 235));
        }

        g.setColor(Color.RED);
        int prevX = -1, prevY = -1;
        int puntos = 400;
        for (int i = 0; i <= puntos; i++) {
            double x = min + (max - min) * i / puntos;
            double densidad = lambda * Math.exp(-lambda * x);
            int y = alto - margenInf
                    - (int) (densidad * datos.size() * binW * areaH / (double) maxConteo);
            int xx = margenIzq + (int) ((x - min) / (max - min) * areaW);
            if (prevX >= 0) g.drawLine(prevX, prevY, xx, y);
            prevX = xx;
            prevY = y;
        }

        g.setColor(Color.BLACK);
        g.drawString("Histograma empírico (λ = " + lambda + ")", margenIzq, margenSup - 5);
        g.setColor(Color.RED);
        g.drawString("Densidad teórica", margenIzq, margenSup + 15);

        g.dispose();
        File f = new File(ruta);
        f.getParentFile().mkdirs();
        ImageIO.write(img, "png", f);
    }

    public static void guardarComparativa(double[] lambdas, List<List<Double>> muestras,
                                          String ruta, int ancho, int alto) throws IOException {
        BufferedImage img = new BufferedImage(ancho, alto, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ancho, alto);

        int margenIzq = 80, margenDer = 40, margenSup = 40, margenInf = 80;
        int areaW = ancho - margenIzq - margenDer;
        int areaH = alto - margenSup - margenInf;

        double xmax = 10.0;
        int bins = 50;
        double binW = xmax / bins;
        Color[] colores = {Color.BLUE, new Color(0, 150, 0), Color.RED};

        double ymax = 0.0;
        for (double l : lambdas) ymax = Math.max(ymax, l);
        ymax *= 1.25;

        g.setColor(Color.BLACK);
        g.drawLine(margenIzq, alto - margenInf, margenIzq, margenSup);
        g.drawLine(margenIzq, alto - margenInf, ancho - margenDer, alto - margenInf);
        g.drawString("x", ancho - margenDer - 10, alto - margenInf + 25);
        g.drawString("f(x)", 10, margenSup - 10);

        for (int li = 0; li < lambdas.length; li++) {
            double l = lambdas[li];
            Color c = colores[li % colores.length];
            List<Double> muestra = muestras.get(li);

            int[] conteos = new int[bins];
            for (double d : muestra) {
                int idx = (int) (d / binW);
                if (idx >= bins) idx = bins - 1;
                if (idx < 0) idx = 0;
                conteos[idx]++;
            }

            g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 70));
            for (int i = 0; i < bins; i++) {
                double densidad = conteos[i] / (double) (muestra.size() * binW);
                int px = margenIzq + (int) (i * areaW / (double) bins);
                int pw = Math.max(1, areaW / bins);
                int py = alto - margenInf - (int) (densidad / ymax * areaH);
                g.fillRect(px, py, pw, alto - margenInf - py);
            }

            g.setColor(c);
            int prevX = -1, prevY = -1;
            int puntos = 500;
            for (int i = 0; i <= puntos; i++) {
                double x = xmax * i / puntos;
                double y = l * Math.exp(-l * x);
                int px = margenIzq + (int) (x / xmax * areaW);
                int py = alto - margenInf - (int) (y / ymax * areaH);
                if (prevX >= 0) g.drawLine(prevX, prevY, px, py);
                prevX = px;
                prevY = py;
            }

            g.setColor(Color.BLACK);
            g.drawString("λ = " + l + " (barras: empírico, línea: teórico)",
                    margenIzq + 10, margenSup + 20 + li * 20);
        }

        g.setColor(Color.BLACK);
        g.drawString("Comparativa de distribuciones exponenciales al modificar λ",
                margenIzq, margenSup - 10);

        g.dispose();
        File f = new File(ruta);
        f.getParentFile().mkdirs();
        ImageIO.write(img, "png", f);
    }
}
