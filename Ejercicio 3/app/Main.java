package app;

import controller.TiendaController;
import view.MenuView;

public class Main {
    public static void main(String[] args) {
        MenuView vista = new MenuView(); // Crea la vista de consola
        TiendaController controlador = new TiendaController(vista); // Conecta la vista con el modelo
        controlador.iniciar(); // Inicia el menú principal
    }
}
