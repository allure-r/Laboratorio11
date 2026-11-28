package laboratorio11.casainteligente.strategy;

import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.Luz;

public interface PoliticaAlarma {
    // Método que cada política implementará para responder ante un movimiento
    String responder(Evento evento, List<Luz> luces);
    // Método que retorna el nombre de la política
    String getNombre();
}
