package behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

interface MineVisitor {
    void visit(Tunnel tunnel);
    void visit(Storage storage);
}

interface MineElement {
    void accept(MineVisitor visitor);
}

class Tunnel implements MineElement {
    public void accept(MineVisitor visitor) {
        visitor.visit(this);
    }
}

class Storage implements MineElement {
    public void accept(MineVisitor visitor) {
        visitor.visit(this);
    }
}

class SafetyInspector implements MineVisitor {
    public void visit(Tunnel tunnel) {
        System.out.println("Інспектор перевіряє тунель на безпеку.");
    }

    public void visit(Storage storage) {
        System.out.println("Інспектор перевіряє склад.");
    }
}

public class VisitorDemo {
    public static void run() {
        List<MineElement> elements = new ArrayList<>();
        elements.add(new Tunnel());
        elements.add(new Storage());
        SafetyInspector inspector = new SafetyInspector();
        for (MineElement el : elements) {
            el.accept(inspector);
        }
    }
}