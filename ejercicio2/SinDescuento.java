package laboratorio11.ejercicio2;

import java.util.List;

public class SinDescuento implements EstrategiaDeDescuento {
    @Override
    public double aplicarDescuento(List<Producto> productos) {
        // Tenemos la variable 'total' que almacena la suma de los precios
        double total = 0;

        // Recorremos los productos y sumamos sus precios
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        // Retornamos el total sin aplicar descuentos
        return total;
    }
}
