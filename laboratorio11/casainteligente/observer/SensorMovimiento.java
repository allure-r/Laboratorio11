package laboratorio11.casainteligente.observer;

import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.TipoEvento;

public class SensorMovimiento extends Sensor {
    // Constructor que permite registrar un sensor de movimiento
    public SensorMovimiento(int id, String nombre, String habitacion) {
        super(id, nombre, habitacion);
    }
    
    // Simula la detección de movimiento y notifica a los observadores
    public void detectarMovimiento() {
        Evento evento = new Evento(
                TipoEvento.MOVIMIENTO, getHabitacion(), 1,
                "Movimiento detectado en " + getHabitacion()
        );
        notificarObservadores(evento);
    }
}
