package laboratorio11.casainteligente.strategy;

import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.Luz;

// Implementamos la estrategia de alarma silenciosa
public class AlarmaSilenciosa implements PoliticaAlarma {
    @Override
    public String responder(Evento evento, List<Luz> luces) {
        // Registramos la alerta sin generar ruido ni modificar el estado de las luces
        return "Alerta silenciosa registrada: " + evento.getMensaje();
    }

    @Override
    public String getNombre() {
        // Retornamos el nombre de esta estrategia de alarma
        return "Silenciosa";
    }
}