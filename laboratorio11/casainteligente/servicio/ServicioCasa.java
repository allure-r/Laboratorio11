package laboratorio11.casainteligente.servicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import laboratorio11.casainteligente.command.*;
import laboratorio11.casainteligente.modelo.*;
import laboratorio11.casainteligente.observer.*;
import laboratorio11.casainteligente.strategy.*;

public class ServicioCasa {
    private List<Luz> luces;
    private List<Puerta> puertas;
    private Termostato termostato;
    private List<SensorMovimiento> sensoresMovimiento;
    private List<SensorTemperatura> sensoresTemperatura;
    private List<PanelControl> paneles;
    private RegistroEventos registro;
    private Alarma alarma;
    private Climatizador climatizador;
    private GestorComandos gestorComandos;

    // Constructor que inicializa las listas, los observadores y el gestor de comandos
    public ServicioCasa() {
        luces = new ArrayList<>();
        puertas = new ArrayList<>();
        sensoresMovimiento = new ArrayList<>();
        sensoresTemperatura = new ArrayList<>();
        paneles = new ArrayList<>();
        registro = new RegistroEventos();
        alarma = new Alarma(new AlarmaSilenciosa(), luces);
        gestorComandos = new GestorComandos();
    }

    // Registra una luz en la casa
    public void registrarLuz(Luz luz) {
        if (luz == null || buscarLuz(luz.getId()) != null) {
            System.out.println("No se pudo registrar la luz");
            return;
        }
        luces.add(luz);
    }

    // Registra una puerta en la casa
    public void registrarPuerta(Puerta puerta) {
        if (puerta == null || buscarPuerta(puerta.getId()) != null) {
            System.out.println("No se pudo registrar la puerta");
            return;
        }
        puertas.add(puerta);
    }

    // Registra el termostato y crea el climatizador que lo controla
    public void registrarTermostato(Termostato termostato) {
        if (termostato == null || this.termostato != null) {
            System.out.println("No se pudo registrar el termostato");
            return;
        }
        this.termostato = termostato;
        this.climatizador = new Climatizador(termostato, new ModoConfort());
        // Suscribimos el climatizador a los sensores de temperatura ya registrados
        for (SensorTemperatura sensor : sensoresTemperatura) {
            sensor.agregarObservador(climatizador);
        }
    }

    // Registra un sensor de movimiento y suscribe la alarma y el registro de eventos
    public void registrarSensorMovimiento(SensorMovimiento sensor) {
        if (sensor == null || buscarSensor(sensor.getId()) != null) {
            System.out.println("No se pudo registrar el sensor de movimiento");
            return;
        }
        sensoresMovimiento.add(sensor);
        sensor.agregarObservador(alarma);
        sensor.agregarObservador(registro);
    }

    // Registra un sensor de temperatura y suscribe el climatizador y el registro de eventos
    public void registrarSensorTemperatura(SensorTemperatura sensor) {
        if (sensor == null || buscarSensor(sensor.getId()) != null) {
            System.out.println("No se pudo registrar el sensor de temperatura");
            return;
        }
        sensoresTemperatura.add(sensor);
        sensor.agregarObservador(registro);
        if (climatizador != null) {
            sensor.agregarObservador(climatizador);
        }
    }

    // Registra un panel de control (no recibe eventos hasta que se suscriba a un sensor)
    public void registrarPanel(PanelControl panel) {
        if (panel == null) {
            System.out.println("No se pudo registrar el panel");
            return;
        }
        paneles.add(panel);
    }

    // Retorna la lista de luces
    public List<Luz> getLuces() {
        return Collections.unmodifiableList(luces);
    }

    // Retorna la lista de puertas
    public List<Puerta> getPuertas() {
        return Collections.unmodifiableList(puertas);
    }

    // Retorna el termostato de la casa
    public Termostato getTermostato() {
        return termostato;
    }

    // Retorna todos los sensores registrados
    public List<Sensor> getSensores() {
        List<Sensor> sensores = new ArrayList<>();
        sensores.addAll(sensoresMovimiento);
        sensores.addAll(sensoresTemperatura);
        return sensores;
    }

    // Retorna la lista de paneles de control
    public List<PanelControl> getPaneles() {
        return Collections.unmodifiableList(paneles);
    }

    // Retorna el registro de eventos
    public RegistroEventos getRegistro() {
        return registro;
    }

    // Retorna la alarma de la casa
    public Alarma getAlarma() {
        return alarma;
    }

    // Retorna el climatizador de la casa
    public Climatizador getClimatizador() {
        return climatizador;
    }

    // Retorna el historial de comandos ejecutados
    public List<String> getHistorial() {
        return gestorComandos.getHistorial();
    }

    // Busca una luz mediante su identificador
    public Luz buscarLuz(int id) {
        for (Luz luz : luces) {
            if (luz.getId() == id) {
                return luz;
            }
        }
        return null;
    }

    // Busca una puerta mediante su identificador
    public Puerta buscarPuerta(int id) {
        for (Puerta puerta : puertas) {
            if (puerta.getId() == id) {
                return puerta;
            }
        }
        return null;
    }

    // Busca un sensor mediante su identificador
    public Sensor buscarSensor(int id) {
        for (Sensor sensor : getSensores()) {
            if (sensor.getId() == id) {
                return sensor;
            }
        }
        return null;
    }

    // Enciende una luz utilizando el patrón Command
    public void encenderLuz(Luz luz) {
        gestorComandos.ejecutarComando(new EncenderLuz(luz));
    }

    // Apaga una luz utilizando el patrón Command
    public void apagarLuz(Luz luz) {
        gestorComandos.ejecutarComando(new ApagarLuz(luz));
    }

    // Abre una puerta utilizando el patrón Command
    public void abrirPuerta(Puerta puerta) {
        gestorComandos.ejecutarComando(new AbrirPuerta(puerta));
    }

    // Cierra una puerta utilizando el patrón Command
    public void cerrarPuerta(Puerta puerta) {
        gestorComandos.ejecutarComando(new CerrarPuerta(puerta));
    }

    // Ajusta la temperatura del termostato utilizando el patrón Command
    public void ajustarTemperatura(double temperatura) {
        if (termostato == null) {
            System.out.println("No existe un termostato registrado");
            return;
        }
        gestorComandos.ejecutarComando(new AjustarTemperatura(termostato, temperatura));
    }

    // Activa la alarma utilizando el patrón Command
    public void activarAlarma() {
        gestorComandos.ejecutarComando(new ActivarAlarma(alarma));
    }

    // Desactiva la alarma utilizando el patrón Command
    public void desactivarAlarma() {
        gestorComandos.ejecutarComando(new DesactivarAlarma(alarma));
    }

    // Ejecuta una escena formada por varios comandos
    public void ejecutarEscena(int opcion) {
        List<Comando> comandos = new ArrayList<>();
        String nombre;

        switch (opcion) {
            case 1: // Comando 1: Noche
                nombre = "Noche";
                agregarApagadoDeLuces(comandos);
                agregarCierreDePuertas(comandos);
                comandos.add(new ActivarAlarma(alarma));
                break;
            case 2: // Comando 2: Llegada
                nombre = "Llegada a casa";
                comandos.add(new DesactivarAlarma(alarma));
                // Encendemos solo las luces de la sala
                for (Luz luz : luces) {
                    if (luz.getHabitacion().equalsIgnoreCase("Sala")) {
                        comandos.add(new EncenderLuz(luz));
                    }
                }
                break;
            default: // Comando 3: Salir de casa
                nombre = "Salir de casa";
                agregarApagadoDeLuces(comandos);
                agregarCierreDePuertas(comandos);
                comandos.add(new ActivarAlarma(alarma));
                if (termostato != null) {
                    comandos.add(new AjustarTemperatura(termostato, 18));
                }
                break;
        }
        gestorComandos.ejecutarComando(new EscenaComando(nombre, comandos));
    }

    // Agrega a una lista los comandos que apagan todas las luces
    private void agregarApagadoDeLuces(List<Comando> comandos) {
        for (Luz luz : luces) {
            comandos.add(new ApagarLuz(luz));
        }
    }

    // Agrega a una lista los comandos que cierran todas las puertas
    private void agregarCierreDePuertas(List<Comando> comandos) {
        for (Puerta puerta : puertas) {
            comandos.add(new CerrarPuerta(puerta));
        }
    }

    // Deshace la última operación realizada
    public void deshacer() {
        gestorComandos.deshacerUltimo();
    }

    // Rehace la última operación deshecha
    public void rehacer() {
        gestorComandos.rehacerUltimo();
    }

    // Cambia la política de respuesta de la alarma
    public void cambiarPolitica(PoliticaAlarma politica) {
        alarma.setPolitica(politica);
        System.out.println("Politica de alarma cambiada a: " + politica.getNombre());
    }

    // Cambia el modo de climatización
    public void cambiarModo(ModoClimatizacion modo) {
        if (climatizador == null) {
            System.out.println("No existe un climatizador registrado");
            return;
        }
        climatizador.setModo(modo);
        System.out.println("Modo de climatizacion cambiado a: " + modo.getNombre());
    }

    // Simula la detección de movimiento en un sensor
    public void simularMovimiento(SensorMovimiento sensor) {
        sensor.detectarMovimiento();
    }

    // Simula una medición de temperatura en un sensor
    public void simularTemperatura(SensorTemperatura sensor, double temperatura) {
        sensor.medir(temperatura);
    }

    // Suscribe un panel a un sensor para que reciba sus eventos
    public void suscribirPanel(PanelControl panel, Sensor sensor) {
        if (sensor.tieneObservador(panel)) {
            System.out.println("El panel ya esta suscrito a este sensor");
            return;
        }
        sensor.agregarObservador(panel);
        System.out.println(panel.getNombre() + " ahora recibe eventos de: " + sensor.getNombre());
    }

    // Cancela la suscripción de un panel a un sensor
    public void desuscribirPanel(PanelControl panel, Sensor sensor) {
        if (!sensor.tieneObservador(panel)) {
            System.out.println("El panel no esta suscrito a este sensor");
            return;
        }
        sensor.eliminarObservador(panel);
        System.out.println(panel.getNombre() + " ya no recibe eventos de: " + sensor.getNombre());
    }
}
