package laboratorio11.casainteligente.strategy;

import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.Luz;

// Implementamos la estrategia de alarma que activa la sirena y enciende las luces
public class AlarmaSirena implements PoliticaAlarma {
    @Override
    public String responder(Evento evento, List<Luz> luces) {
        // Contamos la cantidad de luces que se encontraban apagadas
        int encendidas = 0;
        // Recorremos las luces y encendemos las que estaban apagadas
        for (Luz luz : luces) {
            // Verificamos si la luz se encuentra apagada
            if (!luz.isEncendida()) {
                // Encendemos la luz
                luz.setEncendida(true);
                // Aumentamos el contador de luces encendidas
                encendidas++;
            }
        }
        // Retornamos el mensaje indicando que se activo la sirena y cuantas luces se encendieron
        return "SIRENA ACTIVADA por " + evento.getMensaje()
                + ". Luces encendidas automaticamente: " + encendidas;
    }

    @Override
    public String getNombre() {
        // Retornamos el nombre de esta estrategia de alarma
        return "Sirena";
    }
}