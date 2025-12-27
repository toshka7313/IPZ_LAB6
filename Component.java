package work6;

import java.util.List;

/**
 * Абстрактний клас компонента композитної структури.
 * Визначає загальні властивості та методи для роботи з ітераторами.
 */
public abstract class Component {
    protected String name;

    public Component(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    /**
     * Метод додавання компонента (за замовчуванням викидає виключення).
     */
    public void add(Component c) {
        throw new UnsupportedOperationException("Неможливо додати до листового елемента");
    }

    /**
     * Метод видалення компонента.
     */
    public void remove(Component c) {
        throw new UnsupportedOperationException("Неможливо видалити з листового елемента");
    }

    /**
     * Фабричний метод для створення ітератора.
     * @param traversalType Тип обходу ("DFS" або "BFS").
     * @return Відповідний ітератор.
     */
    public abstract Iterator createIterator(String traversalType);

    // Метод для отримання дочірніх елементів (потрібен для ітераторів)
    public abstract List<Component> getChildren();
}
