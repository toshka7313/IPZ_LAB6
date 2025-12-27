package work6;

import java.util.NoSuchElementException;

/**
 * Допоміжний ітератор для одного елемента (Leaf).
 */
public class SingleElementIterator implements Iterator {
    private Component element;
    private boolean visited = false;

    public SingleElementIterator(Component element) {
        this.element = element;
    }

    @Override
    public boolean hasNext() {
        return !visited;
    }

    @Override
    public Component next() {
        if (visited) throw new NoSuchElementException();
        visited = true;
        return element;
    }
}