package laboratorio11.ejercicio2;

public class Producto {
    private String nombre;
    private double precio;
    // Constructor que nos permite registrar los datos de un producto
    public Producto(String nombre, double precio) {
        // Verificamos que el nombre no esté vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacio");
        }
        // Verificamos que el precio sea mayor que cero
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio del producto debe ser mayor que cero");
        }
        // Luego de las validaciones asignamos el nombre y precio
        this.nombre = nombre.trim();
        this.precio = precio;
    }
    // Retornamos el nombre del producto
    public String getNombre() {
        return nombre;
    }
    // Retornamos el precio del producto
    public double getPrecio() {
        return precio;
    }
}