package work6;

import java.util.ArrayList;
import java.util.List;

/**
 * Листовий елемент (Leaf), який не містить підлеглих елементів.
 */
public class Leaf extends Component {

    public Leaf(String name) {
        super(name);
    }

    @Override
    public Iterator createIterator(String traversalType) {
        // Листовий елемент повертає ітератор, який містить лише його самого
        return new SingleElementIterator(this);
    }

    @Override
    public List<Component> getChildren() {
        return new ArrayList<>(); // Порожній список
    }
}
