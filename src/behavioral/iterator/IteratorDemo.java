package behavioral.iterator;

interface Iterator<T> {
    boolean hasNext();
    T next();
}

interface IterableCollection<T> {
    Iterator<T> createIterator();
}

class MineralCollection implements IterableCollection<String> {
    private String[] minerals = {"Вугілля", "Залізо", "Золото"};

    public Iterator<String> createIterator() {
        return new Iterator<String>() {
            private int index = 0;

            public boolean hasNext() {
                return index < minerals.length;
            }

            public String next() {
                return minerals[index++];
            }
        };
    }
}

public class IteratorDemo {
    public static void run() {
        MineralCollection minerals = new MineralCollection();
        Iterator<String> iterator = minerals.createIterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}