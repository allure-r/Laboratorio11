package laboratorio11.casainteligente;

import java.util.List;
import java.util.Scanner;

import laboratorio11.casainteligente.modelo.*;
import laboratorio11.casainteligente.observer.*;
import laboratorio11.casainteligente.servicio.ServicioCasa;
import laboratorio11.casainteligente.strategy.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Creamos el servicio principal de la casa
        ServicioCasa casa = new ServicioCasa();
        // Registramos los dispositivos para realizar las pruebas
        casa.registrarLuz(new Luz(1, "Luz principal", "Sala"));
        casa.registrarLuz(new Luz(2, "Luz de lectura", "Dormitorio"));
        casa.registrarLuz(new Luz(3, "Luz de mesa", "Cocina"));
        casa.registrarPuerta(new Puerta(1, "Puerta principal", "Entrada"));
        casa.registrarPuerta(new Puerta(2, "Puerta del garaje", "Garaje"));
        casa.registrarTermostato(new Termostato(1, "Termostato central", "Sala", 22));
        // Registramos los sensores (la alarma, el climatizador y el registro se suscriben solos)
        casa.registrarSensorMovimiento(new SensorMovimiento(1, "Sensor de la sala", "Sala"));
        casa.registrarSensorMovimiento(new SensorMovimiento(2, "Sensor del garaje", "Garaje"));
        casa.registrarSensorTemperatura(new SensorTemperatura(3, "Sensor de temperatura", "Sala"));
        // Registramos los paneles (no reciben eventos hasta que se suscriban a un sensor)
        casa.registrarPanel(new PanelControl("Panel del dueño"));
        casa.registrarPanel(new PanelControl("Panel de seguridad"));
        
        int opcion;
        // Mostramos el menú hasta que el usuario decida salir
        do {
            System.out.println("\n==========================================");
            System.out.println("            CASA INTELIGENTE               ");
            System.out.println("==========================================");
            System.out.println("1.  Mostrar dispositivos");
            System.out.println("2.  Controlar luces");
            System.out.println("3.  Controlar puertas");
            System.out.println("4.  Ajustar termostato");
            System.out.println("5.  Gestionar alarma");
            System.out.println("6.  Cambiar modo de climatizacion");
            System.out.println("7.  Ejecutar escena");
            System.out.println("8.  Simular sensor");
            System.out.println("9.  Suscripciones de paneles");
            System.out.println("10. Consultar bandeja de un panel");
            System.out.println("11. Ver registro de eventos");
            System.out.println("12. Deshacer ultima operacion");
            System.out.println("13. Rehacer operacion");
            System.out.println("14. Ver historial de comandos");
            System.out.println("15. Salir");
            System.out.println("==========================================");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero(scanner, 1, 15);
            // Ejecutamos la opción seleccionada
            switch (opcion) {
                case 1:
                    mostrarDispositivos(casa);
                    break;
                case 2:
                    controlarLuces(scanner, casa);
                    break;
                case 3:
                    controlarPuertas(scanner, casa);
                    break;
                case 4:
                    ajustarTermostato(scanner, casa);
                    break;
                case 5:
                    gestionarAlarma(scanner, casa);
                    break;
                case 6:
                    cambiarModoClimatizacion(scanner, casa);
                    break;
                case 7:
                    ejecutarEscena(scanner, casa);
                    break;
                case 8:
                    simularSensor(scanner, casa);
                    break;
                case 9:
                    gestionarSuscripciones(scanner, casa);
                    break;
                case 10:
                    consultarBandeja(scanner, casa);
                    break;
                case 11:
                    mostrarRegistro(casa);
                    break;
                case 12:
                    casa.deshacer();
                    break;
                case 13:
                    casa.rehacer();
                    break;
                case 14:
                    mostrarHistorial(casa);
                    break;
                case 15:
                    System.out.println("\nGracias por utilizar el sistema de casa inteligente");
                    break;
            }
        } while (opcion != 15);
        scanner.close();
    }

    // Muestra el estado de todos los dispositivos de la casa
    public static void mostrarDispositivos(ServicioCasa casa) {
        System.out.println("\n--- LUCES ---");
        for (Luz luz : casa.getLuces()) {
            System.out.println(luz);
        }
        System.out.println("\n--- PUERTAS ---");
        for (Puerta puerta : casa.getPuertas()) {
            System.out.println(puerta);
        }
        System.out.println("\n--- TERMOSTATO ---");
        System.out.println(casa.getTermostato());
        System.out.println("Modo de climatizacion: " + casa.getClimatizador().getModo().getNombre());
        
        System.out.println("\n--- ALARMA ---");
        System.out.println("Estado: " + (casa.getAlarma().isArmada() ? "Activada" : "Desactivada"));
        System.out.println("Politica: " + casa.getAlarma().getPolitica().getNombre());

        System.out.println("\n--- SENSORES ---");
        for (Sensor sensor : casa.getSensores()) {
            System.out.println(sensor);
        }
    }

    // Permite encender o apagar una luz
    public static void controlarLuces(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- CONTROL DE LUCES ---");
        for (Luz luz : casa.getLuces()) {
            System.out.println(luz);
        }
        Luz luz = seleccionarLuz(scanner, casa);
        System.out.println("1. Encender");
        System.out.println("2. Apagar");
        System.out.print("Seleccione una opcion: ");
        int opcion = leerEntero(scanner, 1, 2);
        if (opcion == 1) {
            casa.encenderLuz(luz);
        } else {
            casa.apagarLuz(luz);
        }
    }

    // Permite abrir o cerrar una puerta
    public static void controlarPuertas(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- CONTROL DE PUERTAS ---");
        for (Puerta puerta : casa.getPuertas()) {
            System.out.println(puerta);
        }

        Puerta puerta = seleccionarPuerta(scanner, casa);

        System.out.println("1. Abrir");
        System.out.println("2. Cerrar");
        System.out.print("Seleccione una opcion: ");

        int opcion = leerEntero(scanner, 1, 2);
        if (opcion == 1) {
            casa.abrirPuerta(puerta);
        } else {
            casa.cerrarPuerta(puerta);
        }
    }

    // Permite ajustar la temperatura del termostato
    public static void ajustarTermostato(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- AJUSTE DEL TERMOSTATO ---");
        System.out.println("Temperatura actual: " + casa.getTermostato());
        System.out.print("Ingrese la nueva temperatura (10 a 30): ");
        double temperatura = leerDecimal(scanner, 10, 30);
        casa.ajustarTemperatura(temperatura);
    }

    // Permite activar, desactivar o cambiar la política de la alarma
    public static void gestionarAlarma(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- GESTION DE ALARMA ---");
        System.out.println("Estado actual: " + (casa.getAlarma().isArmada() ? "Activada" : "Desactivada"));
        System.out.println("Politica actual: " + casa.getAlarma().getPolitica().getNombre());
        System.out.println("1. Activar alarma");
        System.out.println("2. Desactivar alarma");
        System.out.println("3. Cambiar politica de respuesta");
        System.out.print("Seleccione una opcion: ");

        int opcion = leerEntero(scanner, 1, 3);
        switch (opcion) {
            case 1:
                casa.activarAlarma();
                break;
            case 2:
                casa.desactivarAlarma();
                break;
            default:
                System.out.println("\n1. Silenciosa (solo registra la alerta)");
                System.out.println("2. Sirena (enciende todas las luces)");
                System.out.println("3. Notificar al dueño (enciende las luces de la habitacion)");
                System.out.print("Seleccione una politica: ");

                int politica = leerEntero(scanner, 1, 3);

                // Seleccionamos la estrategia de respuesta
                PoliticaAlarma estrategia;
                switch (politica) {
                    case 1:
                        estrategia = new AlarmaSilenciosa();
                        break;
                    case 2:
                        estrategia = new AlarmaSirena();
                        break;
                    default:
                        estrategia = new AlarmaNotificarDueno();
                        break;
                }
                casa.cambiarPolitica(estrategia);
                break;
        }
    }

    // Permite cambiar el modo de climatización
    public static void cambiarModoClimatizacion(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- MODO DE CLIMATIZACION ---");
        System.out.println("Modo actual: " + casa.getClimatizador().getModo().getNombre());
        System.out.println("1. Confort (siempre 22 grados)");
        System.out.println("2. Ahorro (temperaturas moderadas: 18, 21 o 26 grados)");
        System.out.println("3. Automatico (21, 22 o 23 grados segun el ambiente)");
        System.out.print("Seleccione una opcion: ");
        int opcion = leerEntero(scanner, 1, 3);
        // Seleccionamos la estrategia de climatización
        ModoClimatizacion modo;
        switch (opcion) {
            case 1:
                modo = new ModoConfort();
                break;
            case 2:
                modo = new ModoAhorro();
                break;
            default:
                modo = new ModoAutomatico();
                break;
        }
        casa.cambiarModo(modo);
    }

    // Permite ejecutar una escena formada por varios comandos
    public static void ejecutarEscena(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- ESCENAS ---");
        System.out.println("1. Noche (apaga luces, cierra puertas, activa alarma)");
        System.out.println("2. Llegada a casa (desactiva alarma, enciende luces de la sala)");
        System.out.println("3. Salir de casa (apaga luces, cierra puertas, activa alarma, termostato a 18)");
        System.out.print("Seleccione una escena: ");

        int opcion = leerEntero(scanner, 1, 3);

        casa.ejecutarEscena(opcion);
    }

    // Permite simular un evento en un sensor
    public static void simularSensor(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- SIMULAR SENSOR ---");
        Sensor sensor = seleccionarSensor(scanner, casa);
        if (sensor instanceof SensorMovimiento) {
            casa.simularMovimiento((SensorMovimiento) sensor);
        } else {
            System.out.print("Ingrese la temperatura ambiente (-10 a 50): ");
            double temperatura = leerDecimal(scanner, -10, 50);
            casa.simularTemperatura((SensorTemperatura) sensor, temperatura);
        }
    }

    // Permite suscribir o desuscribir un panel a un sensor
    public static void gestionarSuscripciones(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- SUSCRIPCIONES DE PANELES ---");
        System.out.println("1. Suscribir un panel a un sensor");
        System.out.println("2. Cancelar la suscripcion de un panel");
        System.out.print("Seleccione una opcion: ");
        int opcion = leerEntero(scanner, 1, 2);
        PanelControl panel = seleccionarPanel(scanner, casa);
        Sensor sensor = seleccionarSensor(scanner, casa);
        if (opcion == 1) {
            casa.suscribirPanel(panel, sensor);
        } else {
            casa.desuscribirPanel(panel, sensor);
        }
    }

    // Muestra las notificaciones recibidas por un panel
    public static void consultarBandeja(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- BANDEJA DE NOTIFICACIONES ---");
        PanelControl panel = seleccionarPanel(scanner, casa);
        List<String> bandeja = panel.getBandeja();
        if (bandeja.isEmpty()) {
            System.out.println("El panel todavia no ha recibido notificaciones");
            return;
        }
        for (String notificacion : bandeja) {
            System.out.println(notificacion);
        }
    }

    // Muestra todos los eventos registrados por los sensores
    public static void mostrarRegistro(ServicioCasa casa) {
        System.out.println("\n--- REGISTRO DE EVENTOS ---");
        if (casa.getRegistro().getEventos().isEmpty()) {
            System.out.println("Todavia no existen eventos registrados");
            return;
        }
        for (Evento evento : casa.getRegistro().getEventos()) {
            System.out.println(evento);
        }
    }

    // Muestra el historial de comandos ejecutados
    public static void mostrarHistorial(ServicioCasa casa) {
        System.out.println("\n--- HISTORIAL DE COMANDOS ---");
        List<String> historial = casa.getHistorial();
        if (historial.isEmpty()) {
            System.out.println("Todavia no existen operaciones registradas");
            return;
        }
        int numero = 1;
        for (String descripcion : historial) {
            System.out.println(numero + ". " + descripcion);
            numero++;
        }
    }

    // Permite seleccionar una luz registrada
    public static Luz seleccionarLuz(Scanner scanner, ServicioCasa casa) {
        while (true) {
            int id = leerIdentificador(scanner, "Ingrese el identificador de la luz: ");
            Luz luz = casa.buscarLuz(id);
            if (luz != null) {
                return luz;
            }
            System.out.println("No se encontro la luz");
        }
    }

    // Permite seleccionar una puerta registrada
    public static Puerta seleccionarPuerta(Scanner scanner, ServicioCasa casa) {
        while (true) {
            int id = leerIdentificador(scanner, "Ingrese el identificador de la puerta: ");
            Puerta puerta = casa.buscarPuerta(id);
            if (puerta != null) {
                return puerta;
            }
            System.out.println("No se encontro la puerta");
        }
    }

    // Permite seleccionar un sensor registrado
    public static Sensor seleccionarSensor(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- SENSORES ---");
        for (Sensor sensor : casa.getSensores()) {
            System.out.println(sensor);
        }
        while (true) {
            int id = leerIdentificador(scanner, "Ingrese el identificador del sensor: ");
            Sensor sensor = casa.buscarSensor(id);
            if (sensor != null) {
                return sensor;
            }
            System.out.println("No se encontro el sensor");
        }
    }

    // Permite seleccionar un panel de control registrado
    public static PanelControl seleccionarPanel(Scanner scanner, ServicioCasa casa) {
        System.out.println("\n--- PANELES ---");
        int numero = 1;
        for (PanelControl panel : casa.getPaneles()) {
            System.out.println(numero + ". " + panel.getNombre());
            numero++;
        }
        System.out.print("Seleccione un panel: ");
        int opcion = leerEntero(scanner, 1, casa.getPaneles().size());
        return casa.getPaneles().get(opcion - 1);
    }

    // Solicita un identificador y verifica que sea un número positivo
    public static int leerIdentificador(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int numero = Integer.parseInt(scanner.nextLine().trim());
                if (numero > 0) {
                    return numero;
                }
                System.out.println("El identificador debe ser positivo");
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido");
            }
        }
    }

    // Solicita un número entero dentro de un rango permitido
    public static int leerEntero(Scanner scanner, int minimo, int maximo) {
        int numero;
        while (true) {
            try {
                numero = Integer.parseInt(scanner.nextLine().trim());
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.print("Ingrese un numero entre " + minimo + " y " + maximo + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero entero valido: ");
            }
        }
    }

    // Solicita un número decimal dentro de un rango permitido
    public static double leerDecimal(Scanner scanner, double minimo, double maximo) {
        double numero;

        while (true) {
            try {
                numero = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (numero >= minimo && numero <= maximo) {
                    return numero;
                }
                System.out.print("Ingrese un numero entre " + minimo + " y " + maximo + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero valido: ");
            }
        }
    }
}
