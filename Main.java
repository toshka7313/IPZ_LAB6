package work6;

public class Main {
    public static void main(String[] args) {
        System.out.println("============= ЗАВДАННЯ 1: PROTOTYPE =============");
        demonstratePrototype();

        System.out.println("\n============= ЗАВДАННЯ 2: COMPOSITE + ITERATOR =============");
        demonstrateCompositeIterator();
    }

    private static void demonstratePrototype() {
        // 1. Створення структури
        DocumentPage originalPage = new DocumentPage("Сторінка 1");
        TextBlock text1 = new TextBlock("Текст А");
        TextBlock text2 = new TextBlock("Текст Б");

        originalPage.addElement(text1);
        originalPage.addElement(text2);

        System.out.println("\n--- Оригінал ---");
        originalPage.display();

        // 2. Клонування
        DocumentPage shallowCopy = originalPage.clone();
        shallowCopy.setName("Клон (Поверхневий)");

        DocumentElement deepCopy = originalPage.deepClone();
        // Приведення типів для доступу до методу, якого немає в абстрактному класі, або просто setName
        ((DocumentElement)deepCopy).setName("Клон (Глибокий)");

        // 3. Зміна оригіналу (змінюємо ім'я вкладеного об'єкта)
        System.out.println("\n--- Модифікація першого текстового блоку в оригіналі ---");
        text1.setName("Текст А (ЗМІНЕНО)");

        // 4. Перевірка результатів
        System.out.println("\nПеревірка Оригіналу:");
        originalPage.display(); // Має бути змінений

        System.out.println("\nПеревірка Поверхневої копії (Shallow):");
        // Поверхнева копія посилається на ті ж самі об'єкти, тому зміни відобразяться і тут
        shallowCopy.display();

        System.out.println("\nПеревірка Глибокої копії (Deep):");
        // Глибока копія має власні незалежні об'єкти, зміни оригіналу на неї не впливають
        deepCopy.display();
    }

    private static void demonstrateCompositeIterator() {
        // Створення дерева
        // Root
        //  |-- Branch 1
        //  |    |-- Leaf 1.1
        //  |    |-- Leaf 1.2
        //  |-- Leaf 2

        Composite root = new Composite("Root");
        Composite branch1 = new Composite("Branch 1");
        Leaf leaf11 = new Leaf("Leaf 1.1");
        Leaf leaf12 = new Leaf("Leaf 1.2");
        Leaf leaf2 = new Leaf("Leaf 2");

        root.add(branch1);
        root.add(leaf2);
        branch1.add(leaf11);
        branch1.add(leaf12);

        // Демонстрація DFS
        System.out.println("\n--- Обхід у глибину (DFS) ---");
        // Очікувано: Root -> Branch 1 -> Leaf 1.1 -> Leaf 1.2 -> Leaf 2
        Iterator dfsIterator = root.createIterator("DFS");
        while (dfsIterator.hasNext()) {
            Component c = dfsIterator.next();
            System.out.print(c.getName() + " -> ");
        }
        System.out.println("END");

        // Демонстрація BFS
        System.out.println("\n--- Обхід у ширину (BFS) ---");
        // Очікувано: Root -> Branch 1 -> Leaf 2 -> Leaf 1.1 -> Leaf 1.2
        Iterator bfsIterator = root.createIterator("BFS");
        while (bfsIterator.hasNext()) {
            Component c = bfsIterator.next();
            System.out.print(c.getName() + " -> ");
        }
        System.out.println("END");
    }
}
