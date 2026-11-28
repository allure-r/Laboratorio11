package laboratorio11.casainteligente.observer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;

public class PanelControl implements Observador {
    private String nombre;
    private List<String> bandeja;
    // Constructor que permite registrar un panel de control con su bandeja de notificaciones
    public PanelControl(String nombre) {
        // Verificamos que el nombre no esté vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del panel no puede estar vacio");
        }
        this.nombre = nombre.trim();
        this.bandeja = new ArrayList<>();
    }

    @Override
    public void actualizar(Evento evento) {
        // Guardamos la notificación en la bandeja del panel
        bandeja.add(evento.toString());
        // Mostramos la notificación que recibe el panel
        System.out.println("\n--- NOTIFICACIÓN PARA " + nombre + " ---");
        System.out.println(evento.getMensaje());
        System.out.println("------------------------------------------");
    }

    // Retornamos el nombre del panel
    public String getNombre() {
        return nombre;
    }

    // Retornamos las notificaciones recibidas
    public List<String> getBandeja() {
        return Collections.unmodifiableList(bandeja);
    }
}
