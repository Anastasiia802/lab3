package behavioral.template;

abstract class MiningProcess {
    public final void startProcess() {
        survey();
        extract();
        transport();
    }

    protected abstract void survey();
    protected abstract void extract();

    private void transport() {
        System.out.println("Транспортування руди на поверхню.");
    }
}

class CoalMining extends MiningProcess {
    protected void survey() {
        System.out.println("Розвідка вугільного пласта.");
    }

    protected void extract() {
        System.out.println("Видобуток вугілля.");
    }
}

public class TemplateDemo {
    public static void run() {
        MiningProcess coalProcess = new CoalMining();
        coalProcess.startProcess();
    }
}