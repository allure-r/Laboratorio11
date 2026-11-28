package model.observer;

public class Usuario implements Observer {
    private final String nombre;
    private String ultimaNotificacion;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUltimaNotificacion() {
        return ultimaNotificacion;
    }

    @Override
    public void update(String mensaje) {
        ultimaNotificacion = mensaje;
    }
}
