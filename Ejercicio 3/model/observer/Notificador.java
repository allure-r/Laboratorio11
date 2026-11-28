package model.observer;

import java.util.ArrayList;
import java.util.List;

public class Notificador { // Sujeto que mantiene y notifica a los observadores
    private final List<Observer> observers = new ArrayList<>(); // Guarda los usuarios suscritos

    public boolean attach(Observer observer) { // Registra un observador
        if (observer instanceof Usuario) {
            Usuario usuario = (Usuario) observer;
            if (buscarUsuario(usuario.getNombre()) != null) {
                return false;
            }
        }
        observers.add(observer);
        return true;
    }

    public boolean detach(String nombre) { // Retira un usuario de las notificaciones
        Usuario usuario = buscarUsuario(nombre);
        if (usuario == null) {
            return false;
        }
        observers.remove(usuario);
        return true;
    }

    public Usuario buscarUsuario(String nombre) {
        for (Observer observer : observers) {
            if (observer instanceof Usuario) {
                Usuario usuario = (Usuario) observer;
                if (usuario.getNombre().equalsIgnoreCase(nombre)) {
                    return usuario;
                }
            }
        }
        return null;
    }

    public void notifyObservers(String mensaje) { // Avisa a todos los observadores registrados
        for (Observer observer : observers) {
            observer.update(mensaje);
        }
    }

    public List<Usuario> getUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        for (Observer observer : observers) {
            if (observer instanceof Usuario) {
                lista.add((Usuario) observer);
            }
        }
        return lista;
    }

    public boolean estaVacio() {
        return observers.isEmpty();
    }
}
