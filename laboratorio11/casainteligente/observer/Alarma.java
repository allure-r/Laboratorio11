package laboratorio11.casainteligente.observer;

import java.util.List;
import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.Luz;
import laboratorio11.casainteligente.modelo.TipoEvento;
import laboratorio11.casainteligente.strategy.PoliticaAlarma;

public class Alarma implements Observador {
    private boolean armada;
    private PoliticaAlarma politica;
    private List<Luz> luces;
    // Constructor que recibe la política inicial y las luces que puede controlar
    public Alarma(PoliticaAlarma politica, List<Luz> luces) {
        this.armada = false;
        this.politica = politica;
        this.luces = luces;
    }

    @Override
    public void actualizar(Evento evento) {
        // Solo reaccionamos si la alarma está armada
        if (!armada) {
            return;
        }
        // Solo reaccionamos ante eventos de movimiento
        if (evento.getTipo() != TipoEvento.MOVIMIENTO) {
            return;
        }
        // Delegamos la respuesta en la política seleccionada (patrón Strategy)
        String resultado = politica.responder(evento, luces);
        System.out.println("\n[ALARMA - " + politica.getNombre() + "] " + resultado);
    }

    // Verificamos si la alarma está armada
    public boolean isArmada() {
        return armada;
    }

    // Cambiamos el estado de la alarma
    public void setArmada(boolean armada) {
        this.armada = armada;
    }

    // Retornamos la política de respuesta actual
    public PoliticaAlarma getPolitica() {
        return politica;
    }

    // Permite cambiar la política de respuesta en tiempo de ejecución
    public void setPolitica(PoliticaAlarma politica) {
        // Verificamos que exista una política
        if (politica == null) {
            throw new IllegalArgumentException("Debe seleccionar una politica de alarma");
        }
        this.politica = politica;
    }
}
