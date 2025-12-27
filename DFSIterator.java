package work6;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Stack;

/**
 * Ітератор для обходу в глибину (Depth-First Search).
 * Використовує стек (LIFO).
 */
public class DFSIterator implements Iterator {
    private Stack<Component> stack = new Stack<>();

    public DFSIterator(Component root) {
        stack.push(root);
    }

    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    @Override
    public Component next() {
        if (!hasNext()) throw new NoSuchElementException();

        Component current = stack.pop();

        // Для DFS додаємо дітей у стек.
        // Важливо: додаємо у зворотному порядку, щоб при pop() перший елемент був першим.
        List<Component> children = current.getChildren();
        for (int i = children.size() - 1; i >= 0; i--) {
            stack.push(children.get(i));
        }

        return current;
    }
}