package work6;

import java.util.LinkedList;
import java.util.Queue;
import java.util.NoSuchElementException;

/**
 * Ітератор для обходу в ширину (Breadth-First Search).
 * Використовує чергу (FIFO).
 */
public class BFSIterator implements Iterator {
    private Queue<Component> queue = new LinkedList<>();

    public BFSIterator(Component root) {
        queue.add(root);
    }

    @Override
    public boolean hasNext() {
        return !queue.isEmpty();
    }

    @Override
    public Component next() {
        if (!hasNext()) throw new NoSuchElementException();

        Component current = queue.poll();

        // Додаємо всіх дітей у кінець черги
        for (Component child : current.getChildren()) {
            queue.add(child);
        }

        return current;
    }
}