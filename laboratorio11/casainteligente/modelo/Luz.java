package laboratorio11.casainteligente.modelo;

public class Luz extends Dispositivo {
    private boolean encendida;
    // Constructor que permite registrar una luz apagada
    public Luz(int id, String nombre, String habitacion) {
        super(id, nombre, habitacion);
        this.encendida = false;
    }

    // Verificamos si la luz está encendida
    public boolean isEncendida() {
        return encendida;
    }

    // Cambiamos el estado de la luz
    public void setEncendida(boolean encendida) {
        this.encendida = encendida;
    }

    // Retornamos los datos de la luz
    @Override
    public String toString() {
        return getId() + " - " + getNombre() + " (" + getHabitacion() + ") - "
                + (encendida ? "Encendida" : "Apagada");
    }
}
