package laboratorio11.casainteligente.observer;

import laboratorio11.casainteligente.modelo.Evento;

public interface Observador {
    // Método que permite recibir un evento generado por un sensor
    void actualizar(Evento evento);
}
