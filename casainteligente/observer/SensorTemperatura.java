package laboratorio11.casainteligente.observer;

import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.TipoEvento;

public class SensorTemperatura extends Sensor {
    // Constructor que permite registrar un sensor de temperatura
    public SensorTemperatura(int id, String nombre, String habitacion) {
        super(id, nombre, habitacion);
    }

    // Simula una medición de temperatura y notifica a los observadores
    public void medir(double temperatura) {
        Evento evento = new Evento(
                TipoEvento.TEMPERATURA, getHabitacion(), temperatura,
                "Temperatura ambiente en " + getHabitacion() + ": "
                + String.format("%.1f", temperatura) + " °C"
        );
        notificarObservadores(evento);
    }
}
