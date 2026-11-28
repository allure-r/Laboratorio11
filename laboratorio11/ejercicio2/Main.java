package laboratorio11.ejercicio2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Producto> carrito = new ArrayList<>();
        CalculadoraDePrecios calculadora = new CalculadoraDePrecios();
        // Solicitamos la cantidad de productos que se van a registrar
        int cantidad = leerCantidad(scanner);
        // Registramos los productos ingresados por el usuario
        for (int i = 0; i < cantidad; i++) {
            System.out.println("\n--- PRODUCTO " + (i + 1) + " ---");
            // Solicitamos el nombre del producto
            System.out.print("Nombre del producto: ");
            String nombre = scanner.nextLine();
            while (nombre.trim().isEmpty()) {
                System.out.print("El nombre no puede estar vacio. Ingrese nuevamente: ");
                nombre = scanner.nextLine();
            }
            // Solicitamos el precio del producto
            double precio = leerPrecio(scanner);
            // Agregamos el producto al carrito
            carrito.add(new Producto(nombre, precio));
        }
        int opcion;
        // Mostramos el menú hasta que el usuario decida salir
        do {
            System.out.println("\n========== MENU DE DESCUENTOS ==========");
            System.out.println("1. Sin Descuento");
            System.out.println("2. Descuento Fijo (10%)");
            System.out.println("3. Descuento Porcentual (30% si hay 2 o mas productos iguales)");
            System.out.println("4. Descuento Porcentual Acumulado (50% al mas barato si hay 3 o mas)");
            System.out.println("5. Salir");
            System.out.println("========================================");
            System.out.print("Elige una estrategia: ");
            // Verificamos que la opción ingresada sea un número entero
            while (true) {
                try {
                    opcion = Integer.parseInt(scanner.nextLine());
                    if (opcion >= 1 && opcion <= 5) {
                        break;
                    }
                    System.out.print("Opción no valida. Ingrese una opción del 1 al 5: ");
                } catch (NumberFormatException e) {
                    System.out.print("Ingrese un numero entero: ");
                }
            }
            // Seleccionamos la estrategia de descuento según la opción elegida
            switch (opcion) {
                case 1:
                    calculadora.setDescuentoEstrategia(new SinDescuento());
                    mostrarResultado(calculadora, carrito);
                    break;
                case 2:
                    calculadora.setDescuentoEstrategia(new DescuentoFijo());
                    mostrarResultado(calculadora, carrito);
                    break;
                case 3:
                    calculadora.setDescuentoEstrategia(new DescuentoPorcentual());
                    mostrarResultado(calculadora, carrito);
                    break;
                case 4:
                    calculadora.setDescuentoEstrategia(new DescuentoPorcentualAcumulado());
                    mostrarResultado(calculadora, carrito);
                    break;
                case 5:
                    System.out.println("\nSaliendo del sistema...");
                    break;
            }
        } while (opcion != 5);
        scanner.close();
    }
    // Solicitamos la cantidad de productos y verificamos que no sea negativa
    public static int leerCantidad(Scanner scanner) {
        int cantidad;
        while (true) {
            try {
                System.out.print("¿Cuantos productos deseas ingresar?: ");
                cantidad = Integer.parseInt(scanner.nextLine());
                if (cantidad >= 0) {
                    return cantidad;
                }
                System.out.println("La cantidad no puede ser negativa.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una cantidad valida.");
            }
        }
    }
    // Solicitamos el precio y verificamos que sea mayor que cero
    public static double leerPrecio(Scanner scanner) {
        double precio;
        while (true) {
            try {
                System.out.print("Precio del producto: ");
                precio = Double.parseDouble(scanner.nextLine());
                if (precio > 0) {
                    return precio;
                }
                System.out.println("El precio debe ser mayor que cero");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un precio numerico valido");
            }
        }
    }
    // Mostramos el total original, el descuento y el precio final.
    public static void mostrarResultado(CalculadoraDePrecios calculadora, List<Producto> carrito) {
        // Obtiene los resultados de la estrategia seleccionada.
        double totalOriginal = calculadora.calcularTotalOriginal(carrito);
        double descuento = calculadora.calcularDescuento(carrito);
        double totalFinal = calculadora.calcularPrecio(carrito);

        System.out.println("\n========== RESULTADO DE LA COMPRA ==========");
        System.out.printf("Total original:       S/ %.2f%n", totalOriginal);
        System.out.printf("Descuento aplicado:   S/ %.2f%n", descuento);
        System.out.printf("Total a pagar:        S/ %.2f%n", totalFinal);
        System.out.println("============================================");
    }
}
