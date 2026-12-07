package VGUIT.Labs.OOP_3;
//УДАЛИТЬ КОММЕНТЫ ПЕРЕД ЗАЩИТОЙ!!!
//ООП 3 З-3

public class ParallelThreadsDemo {
    public static void main(String[] args) {
        // 1. Описываем задачу (Runnable) для вывода букв от 'A' до 'Z'
        Runnable lettersTask = () -> {
            for (char letter = 'A'; letter <= 'Z'; letter++) {
                System.out.print(letter + " ");
                try {
                    // Небольшая пауза, чтобы наглядно увидеть чередование потоков в консоли
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        // 2. Создаем объект потока с нашей задачей и запускаем его асинхронно
        Thread letterThread = new Thread(lettersTask);
        letterThread.start();

        // 3. Параллельно в главном потоке (main) выводим числа от 1 до 26
        for (int number = 1; number <= 26; number++) {
            System.out.print(number + " ");
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}