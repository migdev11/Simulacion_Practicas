package controller;

public class ResultadoExperimento {
    public final int n;
    public final double piEstimado;
    public final double errorAbsoluto;

    public ResultadoExperimento(int n, double piEstimado, double errorAbsoluto) {
        this.n = n;
        this.piEstimado = piEstimado;
        this.errorAbsoluto = errorAbsoluto;
    }
}
