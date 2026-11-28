package laboratorio11.casainteligente.observer;

import java.util.ArrayList;
import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;

public abstract class Sensor implements Sujeto {
    private int id;
    private String nombre;
    private String habitacion;
    private List<Observador> observadores;

    // Constructor que permite registrar los datos comunes de un sensor
    public Sensor(int id, String nombre, String habitacion) {
        // Verificamos que el identificador sea válido
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser mayor que cero");
        }
        // Verificamos que el nombre no esté vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        // Verificamos que la habitación no esté vacía
        if (habitacion == null || habitacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La habitacion no puede estar vacia");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.habitacion = habitacion.trim();
        this.observadores = new ArrayList<>();
    }

    @Override
    public void agregarObservador(Observador observador) {
        // Agregamos el observador si no estaba registrado
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        // Eliminamos el observador de la lista
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores(Evento evento) {
        // Recorremos una copia de la lista para enviar el evento a cada observador
        for (Observador observador : new ArrayList<>(observadores)) {
            observador.actualizar(evento);
        }
    }

    // Verificamos si un observador está suscrito al sensor
    public boolean tieneObservador(Observador observador) {
        return observadores.contains(observador);
    }

    // Retornamos la cantidad de observadores suscritos
    public int getCantidadObservadores() {
        return observadores.size();
    }

    // Retornamos el identificador del sensor
    public int getId() {
        return id;
    }

    // Retornamos el nombre del sensor
    public String getNombre() {
        return nombre;
    }

    // Retornamos la habitación donde se encuentra el sensor
    public String getHabitacion() {
        return habitacion;
    }
    
    // Retornamos los datos del sensor
    @Override
    public String toString() {
        return id + " - " + nombre + " (" + habitacion + ") - "
                + observadores.size() + " suscriptor(es)";
    }
}
