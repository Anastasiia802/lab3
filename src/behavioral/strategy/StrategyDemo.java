package behavioral.strategy;

interface MiningStrategy {
    void mine();
}

class ExplosiveMining implements MiningStrategy {
    public void mine() {
        System.out.println("Видобуток за допомогою вибухівки.");
    }
}

class MachineMining implements MiningStrategy {
    public void mine() {
        System.out.println("Видобуток комбайном.");
    }
}

class MinerContext {
    private MiningStrategy strategy;

    public void setStrategy(MiningStrategy strategy) {
        this.strategy = strategy;
    }

    public void executeStrategy() {
        strategy.mine();
    }
}

public class StrategyDemo {
    public static void run() {
        MinerContext minerContext = new MinerContext();
        minerContext.setStrategy(new ExplosiveMining());
        minerContext.executeStrategy();
        minerContext.setStrategy(new MachineMining());
        minerContext.executeStrategy();
    }
}