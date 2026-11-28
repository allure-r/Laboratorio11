package laboratorio11.casainteligente.modelo;

public abstract class Dispositivo {
    private int id;
    private String nombre;
    private String habitacion;

    // Constructor que permite registrar los datos comunes de un dispositivo
    public Dispositivo(int id, String nombre, String habitacion) {
        // Verificamos que el identificador sea válido
        if (id <= 0) {
            throw new IllegalArgumentException("El identificador debe ser mayor que cero");
        }
        // Verificamos que el nombre no esté vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        // Verificamos que la habitación no esté vacía
        if (habitacion == null || habitacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La habitacion no puede estar vacia");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.habitacion = habitacion.trim();
    }

    // Retornamos el identificador del dispositivo
    public int getId() {
        return id;
    }

    // Retornamos el nombre del dispositivo
    public String getNombre() {
        return nombre;
    }

    // Retornamos la habitación donde se encuentra el dispositivo
    public String getHabitacion() {
        return habitacion;
    }
}
