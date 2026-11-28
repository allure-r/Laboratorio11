package laboratorio11.casainteligente.strategy;

import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.Luz;

// Implementamos la estrategia de alarma que notifica al dueño de la casa
public class AlarmaNotificarDueno implements PoliticaAlarma {
    @Override
    public String responder(Evento evento, List<Luz> luces) {
        // Recorremos las luces de la casa
        for (Luz luz : luces) {
            // Verificamos si la luz pertenece a la habitación donde se detectó el movimiento
            if (luz.getHabitacion().equalsIgnoreCase(evento.getHabitacion())) {
                // Encendemos la luz de la habitación correspondiente
                luz.setEncendida(true);
            }
        }
        // Retornamos el mensaje indicando que se notificó al dueño y se encendieron las luces de la habitación
        return "Mensaje enviado al dueño: " + evento.getMensaje()
                + ". Se encendieron las luces de " + evento.getHabitacion();
    }

    @Override
    public String getNombre() {
        // Retornamos el nombre de esta estrategia de alarma
        return "Notificar al dueño";
    }
}