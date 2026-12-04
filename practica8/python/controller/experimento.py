from model.exponencial import aplicar_transformada_inversa
from model.uniformes import media_muestral, varianza_muestral
from model.estadisticas import error_porcentual


def ejecutar_experimento(lam, u):
    x = aplicar_transformada_inversa(u, lam)
    media_teorica = 1.0 / lam
    varianza_teorica = 1.0 / (lam ** 2)
    media_exp = media_muestral(x)
    varianza_exp = varianza_muestral(x)
    return {
        "lambda": lam,
        "media_teorica": media_teorica,
        "media_exp": media_exp,
        "varianza_teorica": varianza_teorica,
        "varianza_exp": varianza_exp,
        "error_media": error_porcentual(media_teorica, media_exp),
        "error_varianza": error_porcentual(varianza_teorica, varianza_exp),
        "datos": x,
    }
