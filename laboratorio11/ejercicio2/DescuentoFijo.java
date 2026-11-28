package laboratorio11.ejercicio2;

import java.util.List;

public class DescuentoFijo implements EstrategiaDeDescuento {
    @Override
    public double aplicarDescuento(List<Producto> productos) {
        // Variable 'total' que almacenará la suma de los precios
        double total = 0;
        // Recorremos los productos y sumamos sus precios
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        // Aplicamos el 10% de descuento al total
        return total * 0.90;
    }
}
