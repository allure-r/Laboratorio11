package laboratorio11.casainteligente.modelo;

public class Termostato extends Dispositivo {
    private static final double MINIMA = 10;
    private static final double MAXIMA = 30;
    private double temperatura;
    // Constructor que permite registrar un termostato con una temperatura inicial
    public Termostato(int id, String nombre, String habitacion, double temperatura) {
        super(id, nombre, habitacion);
        validarTemperatura(temperatura);
        this.temperatura = temperatura;
    }

    // Verificamos que la temperatura esté dentro del rango permitido
    private void validarTemperatura(double temperatura) {
        if (temperatura < MINIMA || temperatura > MAXIMA) {
            throw new IllegalArgumentException("La temperatura debe estar entre "
                    + MINIMA + " y " + MAXIMA + " grados");
        }
    }

    // Retornamos la temperatura objetivo del termostato
    public double getTemperatura() {
        return temperatura;
    }

    // Cambiamos la temperatura objetivo del termostato
    public void setTemperatura(double temperatura) {
        validarTemperatura(temperatura);
        this.temperatura = temperatura;
    }

    // Retornamos los datos del termostato
    @Override
    public String toString() {
        return getId() + " - " + getNombre() + " (" + getHabitacion() + ") - "
                + String.format("%.1f", temperatura) + " °C";
    }
}
