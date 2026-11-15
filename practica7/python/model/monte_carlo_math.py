import random


class MonteCarloMath:
    def __init__(self, n):
        self.n = n

    def estimar_pi(self):
        n_c = 0
        random_local = random.random
        for _ in range(self.n):
            x = random_local()
            y = random_local()
            if x * x + y * y <= 1.0:
                n_c += 1
        return 4.0 * (n_c / self.n)
