package work6;

/**
 * Клас, що представляє конкретний елемент, який не містить піделементів.
 * Наприклад: текстовий блок, зображення.
 */
public class TextBlock extends DocumentElement {

    public TextBlock(String name) {
        super(name);
    }

    /**
     * Реалізація глибокого клонування для простого елемента.
     * Оскільки немає вкладених об'єктів, воно схоже на поверхневе, але створює новий об'єкт явно.
     */
    @Override
    public DocumentElement deepClone() {
        System.out.println("Виконується глибоке клонування для: " + this.name);
        return new TextBlock(this.name);
    }
}