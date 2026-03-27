package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String event);
}

class GasSensor {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void detectGas() {
        System.out.println("Датчик: Виявлено газ!");
        for (Observer o : observers) {
            o.update("ГАЗ");
        }
    }
}

class MinerObserver implements Observer {
    public void update(String event) {
        if (event.equals("ГАЗ")) {
            System.out.println("Шахтар одягає маску.");
        }
    }
}

public class ObserverDemo {
    public static void run() {
        GasSensor sensor = new GasSensor();
        MinerObserver minerObs = new MinerObserver();
        sensor.addObserver(minerObs);
        sensor.detectGas();
    }
}