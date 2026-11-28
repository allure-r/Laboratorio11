package laboratorio11.casainteligente.modelo;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private TipoEvento tipo;
    private String habitacion;
    private double valor;
    private String mensaje;
    private String hora;

    // Constructor que permite registrar un evento generado por un sensor
    public Evento(TipoEvento tipo, String habitacion, double valor, String mensaje) {
        // Verificamos que exista un tipo de evento
        if (tipo == null) {
            throw new IllegalArgumentException("Debe indicar el tipo de evento");
        }
        // Verificamos que el mensaje no esté vacío
        if (mensaje == null || mensaje.trim().isEmpty()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacio");
        }
        this.tipo = tipo;
        this.habitacion = habitacion;
        this.valor = valor;
        this.mensaje = mensaje;
        // Guardamos la hora en la que ocurrió el evento
        this.hora = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    // Retornamos el tipo del evento
    public TipoEvento getTipo() {
        return tipo;
    }

    // Retornamos la habitación donde ocurrió el evento
    public String getHabitacion() {
        return habitacion;
    }

    // Retornamos el valor medido por el sensor
    public double getValor() {
        return valor;
    }

    // Retornamos el mensaje del evento
    public String getMensaje() {
        return mensaje;
    }

    // Retornamos la hora del evento
    public String getHora() {
        return hora;
    }

    // Retornamos los datos del evento
    @Override
    public String toString() {
        return "[" + hora + "] " + tipo + " - " + mensaje;
    }
}
