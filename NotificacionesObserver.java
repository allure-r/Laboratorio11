package lab11;


import java.util.ArrayList; // Importa ArrayList para crear una lista dinámica
import java.util.List; // Importa List para almacenar los usuarios suscritos

// Interfaz que representa a los observadores que recibirán las notificaciones
interface Observador {

    void recibirNotificacion(Notificacion notificacion); // Define el método que recibe una notificación
}
// Clase que representa una notificación del sistema
class Notificacion {

    private String mensaje; // Almacena el contenido del mensaje que se enviará

    // Constructor que permite crear una notificación con un mensaje
    public Notificacion(String mensaje) {
        this.mensaje = mensaje; // Guarda el mensaje recibido en el atributo
    }
    // Método que permite obtener el mensaje de la notificación
    public String getMensaje() {
        return mensaje; // Devuelve el contenido del mensaje
    }
}

// Clase que representa a un usuario registrado en el sistema
class UsuarioRegistrado implements Observador {
    private String nombre; // Almacena el nombre del usuario registrado
    // Constructor que recibe el nombre del usuario
    public UsuarioRegistrado(String nombre) {
        this.nombre = nombre; // Asigna el nombre al atributo de la clase
    }
    // Implementa el método definido en la interfaz Observador
    @Override
    public void recibirNotificacion(Notificacion notificacion) {

        // Muestra el nombre del usuario y el mensaje que ha recibido
        System.out.println(nombre + " recibió: " + notificacion.getMensaje());

    }
}

// Clase encargada de administrar las suscripciones y enviar notificaciones
class SistemaNotificaciones {

    private List<Observador> usuarios; // Lista que almacena a los usuarios suscritos
    // Constructor que inicializa la lista de usuarios
    public SistemaNotificaciones() {
        usuarios = new ArrayList<>(); // Crea una lista vacía para registrar suscriptores
    }
    // Método que permite suscribir a un usuario al sistema
    public void suscribir(Observador usuario) {

        // Comprueba que el usuario todavía no esté registrado en la lista
        if (!usuarios.contains(usuario)) {
            usuarios.add(usuario); // Agrega al usuario a la lista de suscriptores
            System.out.println("Usuario suscrito correctamente"); // Confirma la suscripción

        } else {
            System.out.println("El usuario ya está suscrito"); // Evita registrar al mismo usuario nuevamente
        }
    }

    // Método que permite cancelar la suscripción de un usuario
    public void desuscribir(Observador usuario) {

        // Comprueba si el usuario se encuentra en la lista
        if (usuarios.remove(usuario)) {
            System.out.println("Usuario desuscrito correctamente"); // Confirma que se eliminó al usuario
        } else {
            System.out.println("El usuario no estaba suscrito"); // Informa que no se encontró al usuario
        }
    }

    // Método encargado de enviar una notificación a todos los usuarios suscritos
    public void enviarNotificacion(Notificacion notificacion) {

        System.out.println("\nEnviando notificación a los usuarios suscritos"); // Informa que comienza el envío

        // Recorre la lista de todos los usuarios registrados
        for (Observador usuario : usuarios) {
            usuario.recibirNotificacion(notificacion); // Envía automáticamente el mensaje a cada usuario
        }
        // Comprueba si no existen usuarios suscritos
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios suscritos para recibir la notificación"); // Informa que la lista está vacía

        }
    }
}
// Clase principal del programa
public class NotificacionesObserver {

    // Método principal desde donde comienza la ejecución del programa
    public static void main(String[] args) {

        // Crea el sistema encargado de administrar las notificaciones
        SistemaNotificaciones sistema = new SistemaNotificaciones();
        // Crea tres usuarios registrados que implementan la interfaz Observador
        Observador usuario1 = new UsuarioRegistrado("Ana");
        Observador usuario2 = new UsuarioRegistrado("Carlos");
        Observador usuario3 = new UsuarioRegistrado("Maria");
        // Suscribe a los tres usuarios al sistema de notificaciones
        sistema.suscribir(usuario1);
        sistema.suscribir(usuario2);
        sistema.suscribir(usuario3);
        // Muestra el título de la primera notificación
        System.out.println("\n--- Primera notificación: Promociones ---");
        // Crea una notificación sobre las promociones disponibles
        Notificacion promocion = new Notificacion("¡Tenemos nuevas promociones!");
        // Envía la promoción automáticamente a todos los usuarios suscritos
        sistema.enviarNotificacion(promocion);
        // Carlos decide cancelar su suscripción
        System.out.println("\n--- Carlos cancela su suscripción ---");

        sistema.desuscribir(usuario2); // Elimina a Carlos de la lista de suscriptores

        // Muestra el título de la segunda notificación
        System.out.println("\n--- Segunda notificación: Actualización ---");

        // Crea una notificación sobre la actualización de los productos
        Notificacion actualizacion = new Notificacion("Se actualizaron los productos");

        // Envía la actualización solamente a los usuarios que siguen suscritos
        sistema.enviarNotificacion(actualizacion);

        // Muestra el título de la tercera notificación
        System.out.println("\n--- Tercera notificación: Nueva oferta ---");

        // Crea una nueva notificación para los usuarios registrados
        Notificacion oferta = new Notificacion("¡Nueva oferta disponible!");

        // Envía la nueva oferta a los usuarios que permanecen suscritos
        sistema.enviarNotificacion(oferta);

    }
}