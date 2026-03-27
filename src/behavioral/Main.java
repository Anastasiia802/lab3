package behavioral;

import behavioral.chain.ChainDemo;
import behavioral.command.CommandDemo;
import behavioral.iterator.IteratorDemo;
import behavioral.mediator.MediatorDemo;
import behavioral.memento.MementoDemo;
import behavioral.observer.ObserverDemo;
import behavioral.state.StateDemo;
import behavioral.strategy.StrategyDemo;
import behavioral.template.TemplateDemo;
import behavioral.visitor.VisitorDemo;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Chain of Responsibility ---");
        ChainDemo.run();

        System.out.println("\n--- Command ---");
        CommandDemo.run();

        System.out.println("\n--- Iterator ---");
        IteratorDemo.run();

        System.out.println("\n--- Mediator ---");
        MediatorDemo.run();

        System.out.println("\n--- Memento ---");
        MementoDemo.run();

        System.out.println("\n--- Observer ---");
        ObserverDemo.run();

        System.out.println("\n--- State ---");
        StateDemo.run();

        System.out.println("\n--- Strategy ---");
        StrategyDemo.run();

        System.out.println("\n--- Template Method ---");
        TemplateDemo.run();

        System.out.println("\n--- Visitor ---");
        VisitorDemo.run();
    }
}