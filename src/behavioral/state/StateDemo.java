package behavioral.state;

interface CartState {
    void handle();
}

class EmptyState implements CartState {
    public void handle() {
        System.out.println("Візок порожній, готовий до завантаження.");
    }
}

class FullState implements CartState {
    public void handle() {
        System.out.println("Візок повний, відправляється на склад.");
    }
}

class MineCart {
    private CartState state;

    public void setState(CartState state) {
        this.state = state;
    }

    public void performAction() {
        state.handle();
    }
}

public class StateDemo {
    public static void run() {
        MineCart mineCart = new MineCart();
        mineCart.setState(new EmptyState());
        mineCart.performAction();
        mineCart.setState(new FullState());
        mineCart.performAction();
    }
}