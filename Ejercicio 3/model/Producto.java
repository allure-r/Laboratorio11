package model;

public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getSubtotal() {
        return precio * cantidad;
    }

    @Override
    public String toString() {
        return nombre + " | Precio: S/ " + String.format("%.2f", precio)
                + " | Cantidad: " + cantidad
                + " | Subtotal: S/ " + String.format("%.2f", getSubtotal());
    }
}
