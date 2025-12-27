package work6;

import java.util.ArrayList;
import java.util.List;

/**
 * Вузловий елемент (Composite), який містить список підлеглих компонентів.
 */
public class Composite extends Component {
    private List<Component> children = new ArrayList<>();

    public Composite(String name) {
        super(name);
    }

    @Override
    public void add(Component c) {
        children.add(c);
    }

    @Override
    public void remove(Component c) {
        children.remove(c);
    }

    @Override
    public List<Component> getChildren() {
        return children;
    }

    @Override
    public Iterator createIterator(String traversalType) {
        if ("DFS".equalsIgnoreCase(traversalType)) {
            return new DFSIterator(this);
        } else if ("BFS".equalsIgnoreCase(traversalType)) {
            return new BFSIterator(this);
        }
        return null;
    }
}