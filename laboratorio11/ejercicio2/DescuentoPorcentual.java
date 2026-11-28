package laboratorio11.ejercicio2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DescuentoPorcentual implements EstrategiaDeDescuento {
    @Override
    public double aplicarDescuento(List<Producto> productos) {
        // Mapa que almacenará el nombre de cada producto y cuántas veces aparece
        Map<String, Integer> conteo = new HashMap<>();
        // Recorremos los productos para contar cuántas veces se repite cada nombre
        for (Producto p : productos) {
            // Convertimos el nombre a minúsculas para evitar diferencias entre mayúsculas y minúsculas
            String nombre = p.getNombre().toLowerCase();
            // Aumentamos el contador cada vez que encuentra un producto con el mismo nombre
            conteo.put(nombre, conteo.getOrDefault(nombre, 0) + 1);
        }
        // Variable 'total' que almacenará el precio total
        double total = 0;
        // Recorremos los productos para calcular el precio con o sin descuento
        for (Producto p : productos) {
            String nombre = p.getNombre().toLowerCase();
            // Verificamos si existen dos o más productos con el mismo nombre
            if (conteo.get(nombre) >= 2) {
                // Aplicamos el 30% de descuento al producto
                total += p.getPrecio() * 0.70;
            } else {
                // Si el producto no se repite, suma su precio normal
                total += p.getPrecio();
            }
        }
        // Retornamos el precio total después de aplicar los descuentos
        return total;
    }
}