package work6;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас, який може містити інші елементи (DocumentElement).
 * Делегує виконання дій своїм піделементам.
 * Наприклад: сторінка, розділ.
 */
public class DocumentPage extends DocumentElement {
    private List<DocumentElement> children = new ArrayList<>();

    public DocumentPage(String name) {
        super(name);
    }

    /**
     * Додає дочірній елемент.
     * @param element Елемент для додавання.
     */
    public void addElement(DocumentElement element) {
        children.add(element);
        System.out.println("Елемент " + element.getName() + " додано до " + this.name);
    }

    public List<DocumentElement> getChildren() {
        return children;
    }

    @Override
    public void display() {
        System.out.println("Початок відображення контейнера: " + name);
        for (DocumentElement child : children) {
            child.display();
        }
    }

    /**
     * Поверхневе клонування.
     * Список children копіюється як посилання, самі елементи всередині не дублюються.
     */
    @Override
    public DocumentPage clone() {
        DocumentPage copy = (DocumentPage) super.clone();
        // При поверхневому копіюванні створюємо новий список,
        // але заповнюємо його тими ж самими об'єктами.
        copy.children = new ArrayList<>(this.children);
        return copy;
    }

    /**
     * Глибоке клонування.
     * Рекурсивно клонує кожен дочірній елемент.
     */
    @Override
    public DocumentElement deepClone() {
        System.out.println("Виконується глибоке клонування контейнера: " + this.name);
        DocumentPage copy = new DocumentPage(this.name);
        for (DocumentElement child : children) {
            copy.addElement(child.deepClone());
        }
        return copy;
    }
}
