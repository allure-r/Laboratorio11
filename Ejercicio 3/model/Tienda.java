package model;

import java.util.ArrayList;
import java.util.List;

public class Tienda {
    private final List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public boolean estaVacia() {
        return productos.isEmpty();
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Producto producto : productos) {
            subtotal += producto.getSubtotal();
        }
        return subtotal;
    }
}
