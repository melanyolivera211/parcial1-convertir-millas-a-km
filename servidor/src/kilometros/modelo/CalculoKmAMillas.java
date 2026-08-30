package kilometros.modelo;

import java.io.Serializable;

public class CalculoKmAMillas implements Serializable {
    private float kilometros;

    public static class Resultado {
        public float resultado; // Millas
        public String mensaje;
    }

    public CalculoKmAMillas() {}

    public CalculoKmAMillas(float kilometros) {
        this.kilometros = kilometros;
    }

    public Resultado getResultado() {
        Resultado res = new Resultado();
        if (kilometros < 0) {
            res.mensaje = "ERROR: Los kilómetros deben ser mayores o iguales a 0";
            res.resultado = 0.0f;
            return res;
        } else {
            res.resultado = kilometros * 0.621371f;
            res.mensaje = String.format("%.2f km equivalen a %.4f millas", kilometros, res.resultado);
            return res;
        }
    }

    public float getKilometros() {
        return kilometros;
    }

    public void setKilometros(float kilometros) {
        this.kilometros = kilometros;
    }
}
