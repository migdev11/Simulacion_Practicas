package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import model.AceptacionRechazo;
import model.Resultado;

public final class Simulador {
    public static final int[] TAMANIOS = {1000, 5000, 10000};

    public List<Resultado> ejecutar() {
        return ejecutar(false);
    }

    public List<Resultado> ejecutar(boolean complementaria) {
        List<Resultado> resultados = new ArrayList<>();
        AceptacionRechazo generador = new AceptacionRechazo(new Random(), complementaria);

        for (int candidatos : TAMANIOS) {
            resultados.add(generador.generar(candidatos));
        }

        return resultados;
    }
}
