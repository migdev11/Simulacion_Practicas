xpackage model;

import java.util.Random;

public class MonteCarloMath {
    private final int n;
    private final Random random;

    public MonteCarloMath(int n) {
        this.n = n;
        this.random = new Random();
    }

    public double estimarPi() {
        int nC = 0;
        for (int i = 0; i < n; i++) {
            double x = random.nextDouble();
            double y = random.nextDouble();
            if (x * x + y * y <= 1.0) {
                nC++;
            }
        }
        return 4.0 * (nC / (double) n);
    }
}
