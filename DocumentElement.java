package work6;

/**
 * Абстрактний клас, що описує загальні властивості елементів документа.
 * Реалізує інтерфейс Cloneable для підтримки механізму клонування.
 */
public abstract class DocumentElement implements Cloneable {
    protected String name;

    /**
     * Конструктор елемента документа.
     * @param name Назва елемента.
     */
    public DocumentElement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Метод для відображення інформації про елемент (бізнес-логіка).
     * Заглушка з виводом у консоль.
     */
    public void display() {
        System.out.println("Відображення елемента: " + name);
    }

    /**
     * Поверхневе клонування.
     * Копіює об'єкт, але посилання на внутрішні об'єкти залишаються тими самими.
     *
     * @return Поверхнева копія об'єкта.
     */
    @Override
    public DocumentElement clone() {
        try {
            System.out.println("Виконується поверхневе клонування для: " + this.name);
            return (DocumentElement) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    /**
     * Глибоке клонування.
     * Повинно створювати повну копію об'єкта та всіх його піделементів.
     *
     * @return Глибока копія об'єкта.
     */
    public abstract DocumentElement deepClone();
}