package graficas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import javax.imageio.ImageIO;

import model.Distribuciones;

public final class Graficador {
    public static final String DIRECTORIO = "java/src/graficas";
    public static final String NOMBRE_ARCHIVO = "aceptacion_rechazo_10000.png";

    private static final int ANCHO = 1000;
    private static final int ALTO = 650;
    private static final int MARGEN_IZQ = 90;
    private static final int MARGEN_DER = 40;
    private static final int MARGEN_SUP = 70;
    private static final int MARGEN_INF = 80;
    private static final int BINS = 50;

    private Graficador() {
    }

    public static String guardarHistograma(List<Double> muestra) throws IOException {
        File directorio = new File(DIRECTORIO);
        directorio.mkdirs();
        File archivo = new File(directorio, NOMBRE_ARCHIVO);

        BufferedImage imagen = new BufferedImage(ANCHO, ALTO, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, ANCHO, ALTO);

        int areaAncho = ANCHO - MARGEN_IZQ - MARGEN_DER;
        int areaAlto = ALTO - MARGEN_SUP - MARGEN_INF;
        int base = ALTO - MARGEN_INF;
        double min = Distribuciones.LIMITE_INFERIOR;
        double max = Distribuciones.LIMITE_SUPERIOR;
        double anchoBin = (max - min) / BINS;

        int[] conteos = new int[BINS];
        for (double valor : muestra) {
            int indice = (int) ((valor - min) / anchoBin);
            if (indice >= BINS) {
                indice = BINS - 1;
            }
            if (indice < 0) {
                indice = 0;
            }
            conteos[indice]++;
        }

        double maxDensidad = 0.0;
        for (int conteo : conteos) {
            maxDensidad = Math.max(maxDensidad, conteo / (double) (muestra.size() * anchoBin));
        }
        double yMax = Math.max(maxDensidad, Distribuciones.objetivo(max)) * 1.15;

        g.setColor(new Color(230, 230, 230));
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
        for (int i = 0; i <= 10; i++) {
            double valor = i / 10.0;
            int px = MARGEN_IZQ + (int) ((valor - min) / (max - min) * areaAncho);
            g.drawLine(px, MARGEN_SUP, px, base);
            g.setColor(Color.BLACK);
            g.drawString(String.format(Locale.US, "%.1f", valor), px - 9, base + 18);
            g.setColor(new Color(230, 230, 230));
        }
        for (double y = 0.25; y <= yMax; y += 0.25) {
            int py = base - (int) (y / yMax * areaAlto);
            g.drawLine(MARGEN_IZQ, py, ANCHO - MARGEN_DER, py);
            g.setColor(Color.BLACK);
            g.drawString(String.format(Locale.US, "%.2f", y), MARGEN_IZQ - 38, py + 4);
            g.setColor(new Color(230, 230, 230));
        }

        g.setColor(Color.BLACK);
        g.drawLine(MARGEN_IZQ, base, ANCHO - MARGEN_DER, base);
        g.drawLine(MARGEN_IZQ, MARGEN_SUP, MARGEN_IZQ, base);

        g.setColor(new Color(144, 238, 144));
        for (int i = 0; i < BINS; i++) {
            double densidad = conteos[i] / (double) (muestra.size() * anchoBin);
            int px = MARGEN_IZQ + (int) (i * areaAncho / (double) BINS);
            int ancho = Math.max(1, areaAncho / BINS);
            int altura = (int) (densidad / yMax * areaAlto);
            g.fillRect(px, base - altura, ancho, altura);
            g.setColor(Color.BLACK);
            g.drawRect(px, base - altura, ancho, altura);
            g.setColor(new Color(144, 238, 144));
        }

        g.setColor(Color.RED);
        g.setStroke(new BasicStroke(2.5f));
        int prevX = -1;
        int prevY = -1;
        for (int i = 0; i <= 700; i++) {
            double x = min + (max - min) * i / 700.0;
            int px = MARGEN_IZQ + (int) ((x - min) / (max - min) * areaAncho);
            int py = base - (int) (Distribuciones.objetivo(x) / yMax * areaAlto);
            if (prevX >= 0) {
                g.drawLine(prevX, prevY, px, py);
            }
            prevX = px;
            prevY = py;
        }

        g.setStroke(new BasicStroke(1.0f));
        g.setColor(Color.BLACK);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        g.drawString("Aceptacion-rechazo de Von Neumann (N = 10000 candidatos)", MARGEN_IZQ, 30);
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        g.drawString("x", ANCHO - MARGEN_DER + 8, base + 18);
        g.drawString("f(x)", MARGEN_IZQ - 60, MARGEN_SUP - 12);
        g.drawString("Barras: valores aceptados", MARGEN_IZQ + 20, MARGEN_SUP + 10);
        g.setColor(Color.RED);
        g.drawString("Linea: densidad teorica f(x) = 2x", MARGEN_IZQ + 20, MARGEN_SUP + 30);

        g.dispose();
        ImageIO.write(imagen, "png", archivo);
        return archivo.getPath();
    }
}
