package behavioral.memento;

class MineState {
    private int extractedCoal;

    public MineState(int extractedCoal) {
        this.extractedCoal = extractedCoal;
    }

    public int getExtractedCoal() {
        return extractedCoal;
    }
}

class Mine {
    private int extractedCoal;

    public void extract(int amount) {
        extractedCoal += amount;
    }

    public MineState save() {
        return new MineState(extractedCoal);
    }

    public void restore(MineState state) {
        this.extractedCoal = state.getExtractedCoal();
    }

    public void printState() {
        System.out.println("Видобуто: " + extractedCoal + " т.");
    }
}

public class MementoDemo {
    public static void run() {
        Mine mine = new Mine();
        mine.extract(100);
        MineState savedState = mine.save();
        mine.extract(50);
        mine.printState();
        mine.restore(savedState);
        mine.printState();
    }
}