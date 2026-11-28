package view;

import java.util.List;
import java.util.Scanner;
import model.Producto;
import model.observer.Usuario;

public class MenuView implements TiendaView {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void mostrarMenu() {
        System.out.println("========================================");
        System.out.println("       SISTEMA DE PROMOCIONES");
        System.out.println("========================================");
        System.out.println("1. Agregar producto");
        System.out.println("2. Suscribir usuario");
        System.out.println("3. Desuscribir usuario");
        System.out.println("4. Calcular compra con promoción");
        System.out.println("5. Enviar notificación a usuarios");
        System.out.println("6. Mostrar productos");
        System.out.println("7. Mostrar usuarios suscritos");
        System.out.println("0. Salir");
    }

    @Override
    public int leerOpcion() {
        return leerEntero("Seleccione una opción: ");
    }

    @Override
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    @Override
    public int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                mostrarError("Ingrese un número entero válido.");
            }
        }
    }

    @Override
    public double leerDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                String valor = scanner.nextLine().trim().replace(',', '.');
                return Double.parseDouble(valor);
            } catch (NumberFormatException e) {
                mostrarError("Ingrese un precio válido. Ejemplo: 25.50");
            }
        }
    }

    @Override
    public int seleccionarEstrategia() {
        System.out.println("\nSeleccione una estrategia:");
        System.out.println("1. Sin descuento");
        System.out.println("2. Descuento del 10%");
        System.out.println("3. Descuento especial del 20%");
        return leerEntero("Estrategia: ");
    }

    @Override
    public void mostrarProductos(List<Producto> productos, double subtotal) {
        if (productos.isEmpty()) {
            mostrarMensaje("No hay productos registrados.");
            return;
        }
        System.out.println("\n--- PRODUCTOS REGISTRADOS ---");
        for (Producto producto : productos) {
            System.out.println(producto);
        }
        System.out.println("Subtotal: S/ " + formato(subtotal));
    }

    @Override
    public void mostrarUsuarios(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) {
            mostrarMensaje("No hay usuarios suscritos.");
            return;
        }
        System.out.println("\n--- USUARIOS SUSCRITOS ---");
        for (Usuario usuario : usuarios) {
            System.out.println("- " + usuario.getNombre());
        }
    }

    @Override
    public void mostrarResultado(String estrategia, double subtotal, double ahorro, double total) {
        System.out.println("\n--- RESULTADO DE LA PROMOCIÓN ---");
        System.out.println("Estrategia: " + estrategia);
        System.out.println("Subtotal: S/ " + formato(subtotal));
        System.out.println("Descuento: S/ " + formato(ahorro));
        System.out.println("Total a pagar: S/ " + formato(total));
    }

    @Override
    public void mostrarNotificaciones(List<Usuario> usuarios) {
        if (usuarios.isEmpty()) {
            mostrarMensaje("No hay usuarios suscritos.");
            return;
        }
        for (Usuario usuario : usuarios) {
            if (usuario.getUltimaNotificacion() != null) {
                System.out.println("[Notificación para " + usuario.getNombre() + "]: "
                        + usuario.getUltimaNotificacion());
            }
        }
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    @Override
    public void mostrarError(String mensaje) {
        System.out.println(mensaje);
    }

    private String formato(double valor) {
        return String.format("%.2f", valor);
    }
}
