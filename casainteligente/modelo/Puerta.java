package laboratorio11.casainteligente.modelo;

public class Puerta extends Dispositivo {
    private boolean abierta;
    // Constructor que permite registrar una puerta cerrada
    public Puerta(int id, String nombre, String habitacion) {
        super(id, nombre, habitacion);
        this.abierta = false;
    }

    // Verificamos si la puerta está abierta
    public boolean isAbierta() {
        return abierta;
    }

    // Cambiamos el estado de la puerta
    public void setAbierta(boolean abierta) {
        this.abierta = abierta;
    }

    // Retornamos los datos de la puerta
    @Override
    public String toString() {
        return getId() + " - " + getNombre() + " (" + getHabitacion() + ") - "
                + (abierta ? "Abierta" : "Cerrada");
    }
}
