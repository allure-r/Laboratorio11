package laboratorio11.ejercicio2;

import java.util.List;

public class DescuentoPorcentualAcumulado implements EstrategiaDeDescuento {
    @Override
    public double aplicarDescuento(List<Producto> productos) {
        // Verificamos si la lista está vacía
        if (productos.isEmpty()) {
            return 0;
        }
        // Variable 'total' que almacenará la suma de los precios
        double total = 0;
        // Variable 'precioMinimo' que almacena el precio más bajo
        double precioMinimo = Double.MAX_VALUE;
        // Recorremos los productos para calcular el total y encontrar el precio menor
        for (Producto p : productos) {
            total += p.getPrecio();
            // Comparamos los precios para identificar el producto más barato
            if (p.getPrecio() < precioMinimo) {
                precioMinimo = p.getPrecio();
            }
        }
        // Verificamos si existen tres o más productos.
        if (productos.size() >= 3) {
            // Descuenta el 50% del producto que tiene el precio más bajo
            total -= precioMinimo * 0.50;
        }
        // Retornamos el precio final después de aplicar el descuento
        return total;
    }
}