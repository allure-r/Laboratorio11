package laboratorio11.casainteligente.observer;

import laboratorio11.casainteligente.modelo.Evento;

public interface Sujeto {
    // Método que permite registrar un observador
    void agregarObservador(Observador observador);
    // Método que permite eliminar un observador
    void eliminarObservador(Observador observador);
    // Método que permite notificar un evento a todos los observadores
    void notificarObservadores(Evento evento);
}
