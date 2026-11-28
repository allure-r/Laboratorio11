package laboratorio11.casainteligente.observer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;

public class RegistroEventos implements Observador {
    private List<Evento> eventos;
    // Constructor que inicializa el registro de eventos
    public RegistroEventos() {
        eventos = new ArrayList<>();
    }

    @Override
    public void actualizar(Evento evento) {
        // Guardamos el evento para poder consultarlo después
        eventos.add(evento);
    }
    
    // Retornamos los eventos registrados
    public List<Evento> getEventos() {
        return Collections.unmodifiableList(eventos);
    }
}
