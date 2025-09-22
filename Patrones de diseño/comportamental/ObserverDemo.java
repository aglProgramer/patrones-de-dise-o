package comportamental;

import java.util.ArrayList;
import java.util.List;

// Interfaz del observador
interface Observer {
    void update(String message);
}

// Observador concreto
class User implements Observer {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println("🔔 " + name + " recibió notificación: " + message);
    }
}

// Sujeto
class NotificationSystem {
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer obs) {
        observers.add(obs);
    }

    public void detach(Observer obs) {
        observers.remove(obs);
    }

    public void notifyAllObservers(String message) {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }
}

// Main
public class ObserverDemo {
    public static void main(String[] args) {
        NotificationSystem system = new NotificationSystem();

        Observer user1 = new User("Alejandro");
        Observer user2 = new User("María");
        Observer user3 = new User("Carlos");

        system.attach(user1);
        system.attach(user2);

        system.notifyAllObservers("Nuevo mensaje recibido 📩");

        system.detach(user2);
        system.attach(user3);

        system.notifyAllObservers("Pedido enviado 🚚");
    }
}
