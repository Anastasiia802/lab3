package behavioral.mediator;

interface Mediator {
    void notify(Object sender, String event);
}

class ControlCenter implements Mediator {
    private Worker worker;
    private Cart cart;

    public void setWorker(Worker w) {
        this.worker = w;
    }

    public void setCart(Cart c) {
        this.cart = c;
    }

    public void notify(Object sender, String event) {
        if (event.equals("Видобуто")) {
            cart.load();
        }
    }
}

class Worker {
    private Mediator mediator;

    public Worker(Mediator m) {
        this.mediator = m;
    }

    public void mine() {
        System.out.println("Шахтар видобув руду.");
        mediator.notify(this, "Видобуто");
    }
}

class Cart {
    public void load() {
        System.out.println("Візок завантажено.");
    }
}

public class MediatorDemo {
    public static void run() {
        ControlCenter center = new ControlCenter();
        Worker worker = new Worker(center);
        Cart c = new Cart();
        center.setWorker(worker);
        center.setCart(c);
        worker.mine();
    }
}