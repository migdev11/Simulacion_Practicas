package controller;

import model.MonteCarloMath;

public class ExperimentoController {
    public ResultadoExperimento ejecutar(int n) {
        MonteCarloMath modelo = new MonteCarloMath(n);
        double piEstimado = modelo.estimarPi();
        double errorAbsoluto = Math.abs(piEstimado - Math.PI);
        return new ResultadoExperimento(n, piEstimado, errorAbsoluto);
    }
}
