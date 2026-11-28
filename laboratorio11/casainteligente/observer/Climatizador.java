package laboratorio11.casainteligente.observer;

import laboratorio11.casainteligente.modelo.Evento;
import laboratorio11.casainteligente.modelo.Termostato;
import laboratorio11.casainteligente.modelo.TipoEvento;
import laboratorio11.casainteligente.strategy.ModoClimatizacion;

public class Climatizador implements Observador {
    private Termostato termostato;
    private ModoClimatizacion modo;
    // Constructor que recibe el termostato a controlar y el modo inicial
    public Climatizador(Termostato termostato, ModoClimatizacion modo) {
        this.termostato = termostato;
        this.modo = modo;
    }

    @Override
    public void actualizar(Evento evento) {
        // Solo reaccionamos ante mediciones de temperatura
        if (evento.getTipo() != TipoEvento.TEMPERATURA) {
            return;
        }
        // Delegamos el cálculo de la temperatura objetivo en el modo seleccionado (patrón Strategy)
        double objetivo = modo.calcularObjetivo(evento.getValor());
        termostato.setTemperatura(objetivo);
        System.out.println("\n[CLIMATIZADOR - " + modo.getNombre() + "] Ambiente: "
                + String.format("%.1f", evento.getValor()) + " °C -> Termostato ajustado a "
                + String.format("%.1f", objetivo) + " °C");
    }

    // Retornamos el modo de climatización actual
    public ModoClimatizacion getModo() {
        return modo;
    }

    // Permite cambiar el modo de climatización en tiempo de ejecución
    public void setModo(ModoClimatizacion modo) {
        // Verificamos que exista un modo
        if (modo == null) {
            throw new IllegalArgumentException("Debe seleccionar un modo de climatizacion");
        }
        this.modo = modo;
    }
}
