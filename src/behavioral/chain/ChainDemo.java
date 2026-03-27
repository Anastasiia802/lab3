package behavioral.chain;

abstract class Handler {
    protected Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }

    public abstract void handleRequest(String request);
}

class MinerHandler extends Handler {
    public void handleRequest(String request) {
        if (request.equals("Дрібна поломка")) {
            System.out.println("Шахтар полагодив.");
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}

class ManagerHandler extends Handler {
    public void handleRequest(String request) {
        if (request.equals("Обвал")) {
            System.out.println("Менеджер викликає рятувальників.");
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}

public class ChainDemo {
    public static void run() {
        Handler minerHandler = new MinerHandler();
        Handler managerHandler = new ManagerHandler();
        minerHandler.setNext(managerHandler);
        minerHandler.handleRequest("Дрібна поломка");
        minerHandler.handleRequest("Обвал");
    }
}