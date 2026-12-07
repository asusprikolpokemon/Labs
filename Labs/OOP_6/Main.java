package VGUIT.Labs.OOP_6;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        // 1. Создать Queue<String> на основе ArrayDeque и добавить 5 заявок методом offer()
        Queue<String> supportQueue = new ArrayDeque<>();
        supportQueue.offer("Заявка 1: Не работает вход в аккаунт");
        supportQueue.offer("Заявка 2: Ошибка оплаты заказа");
        supportQueue.offer("Заявка 3: Не приходит SMS-код");
        supportQueue.offer("Заявка 4: Вопрос по возврату средств");
        supportQueue.offer("Заявка 5: Сбой в мобильном приложении");

        System.out.println("=== Пункты 1–2. Обычная очередь заявок (ArrayDeque) ===");
        // 2. Методом peek() вывести следующую заявку, не удаляя её
        System.out.println("Следующая заявка (peek): " + supportQueue.peek());
        // Методом poll() обработать две заявки
        System.out.println("Обработана (poll #1): " + supportQueue.poll());
        System.out.println("Обработана (poll #2): " + supportQueue.poll());
        // Вывести оставшиеся заявки
        System.out.println("Оставшиеся заявки в очереди:");
        for (String ticket : supportQueue) {
            System.out.println("  " + ticket);
        }

        // 3. Проверка расстановки скобок с помощью Deque<Character> в роли стека
        // Включаем 1 верную строку и 3 неверные (лишняя закрывающая, лишняя открывающая, неверная пара)
        System.out.println("\n=== Пункт 3. Проверка скобок через Deque<Character> (стек) ===");
        String[] testCases = {
                "{[()]}", // верная
                "(()))",  // неверная: лишняя закрывающая
                "((())",  // неверная: лишняя открывающая
                "([)]"    // неверная: неверная пара
        };
        for (String s : testCases) {
            System.out.println("Строка \"" + s + "\" -> " + (isBalanced(s) ? "сбалансирована" : "ошибка"));
        }

        // 4–5. PriorityQueue<Ticket>: добавляем 5 заявок с разными приоритетами не по порядку
        PriorityQueue<Ticket> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(new Ticket(101, 4));
        priorityQueue.offer(new Ticket(102, 1));
        priorityQueue.offer(new Ticket(103, 5));
        priorityQueue.offer(new Ticket(104, 2));
        priorityQueue.offer(new Ticket(105, 3));

        // 6. Вывод очереди циклом for-each ДО извлечения
        System.out.println("\n=== Пункт 6. Содержимое PriorityQueue при обходе for-each (до извлечения) ===");
        for (Ticket t : priorityQueue) {
            System.out.println("  " + t);
        }
        System.out.println("Пояснение: цикл for-each обходит внутренний массив двоичной кучи, а не отсортированный список.");

        // 5. Вывод порядка обработки через poll()
        System.out.println("\n=== Пункт 5. Порядок обработки PriorityQueue через poll() ===");
        while (!priorityQueue.isEmpty()) {
            System.out.println("  Обработана: " + priorityQueue.poll());
        }

        // 7. Работа с пустой очередью: poll() vs remove()
        System.out.println("\n=== Пункт 7. Работа с пустой очередью ===");
        System.out.println("Результат poll() на пустой очереди: " + priorityQueue.poll());
        try {
            System.out.println("Попытка вызвать remove() на пустой очереди...");
            priorityQueue.remove();
        } catch (NoSuchElementException e) {
            System.out.println("Перехвачено исключение remove(): " + e.getClass().getSimpleName());
        }
    }

    public static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty()) {
                    return false; // лишняя закрывающая скобка
                }
                char top = stack.pop();
                if (!((top == '(' && c == ')') ||
                        (top == '[' && c == ']') ||
                        (top == '{' && c == '}'))) {
                    return false; // неверная пара скобок
                }
            }
        }
        return stack.isEmpty(); // если стек не пуст — осталась лишняя открывающая скобка
    }
}
