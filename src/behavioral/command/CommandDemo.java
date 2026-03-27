package behavioral.command;

interface Command {
    void execute();
}

class Drill {
    public void turnOn() {
        System.out.println("Бур увімкнено.");
    }
}

class DrillOnCommand implements Command {
    private Drill drill;

    public DrillOnCommand(Drill drill) {
        this.drill = drill;
    }

    public void execute() {
        drill.turnOn();
    }
}

public class CommandDemo {
    public static void run() {
        Drill drill = new Drill();
        Command turnOnDrill = new DrillOnCommand(drill);
        turnOnDrill.execute();
    }
}