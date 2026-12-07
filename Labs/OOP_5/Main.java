package VGUIT.Labs.OOP_5;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // 3. Создаём TreeSet<Player> и добавляем 6 игроков (двое с одинаковыми очками)
        TreeSet<Player> leaderboard = new TreeSet<>();
        leaderboard.add(new Player("Shadow", 1500));
        leaderboard.add(new Player("Alice", 2200));
        leaderboard.add(new Player("CyberWolf", 1850));
        leaderboard.add(new Player("Bob", 1850)); // одинаковые очки с CyberWolf
        leaderboard.add(new Player("Kawa", 3000));
        leaderboard.add(new Player("Zed", 950));

        // 4. Добавляем игрока с уже существующими никнеймом и очками
        System.out.println("=== Пункт 4. Попытка добавления игрока-дубликата (Alice, 2200) ===");
        System.out.println("Размер множества до добавления: " + leaderboard.size());
        leaderboard.add(new Player("Alice", 2200));
        System.out.println("Размер множества после добавления: " + leaderboard.size());
        System.out.println("Пояснение: размер не изменился, так как TreeSet проверяет уникальность через compareTo() == 0.");

        // 5. Выводим таблицу лидеров циклом for-each, а также first() и last()
        System.out.println("\n=== Пункт 5. Таблица лидеров (по убыванию очков) ===");
        for (Player player : leaderboard) {
            System.out.println(player);
        }
        System.out.println("Лидер таблицы (first): " + leaderboard.first());
        System.out.println("Последний игрок (last): " + leaderboard.last());

        // 6. Второй TreeSet<Player> с компаратором по никнейму
        System.out.println("\n=== Пункт 6. Список игроков по никнейму (алфавитный порядок) ===");
        TreeSet<Player> byNick = new TreeSet<>(Comparator.comparing(Player::getNick));
        byNick.addAll(leaderboard);
        for (Player player : byNick) {
            System.out.println(player);
        }

        // 7. TreeMap<String, Integer> (никнейм -> очки), заполнение из первого множества
        System.out.println("\n=== Пункт 7. Словарь игроков TreeMap (никнейм -> очки) ===");
        TreeMap<String, Integer> scoreMap = new TreeMap<>();
        for (Player player : leaderboard) {
            scoreMap.put(player.getNick(), player.getScore());
        }
        System.out.println("Первый ключ (firstKey): " + scoreMap.firstKey());
        System.out.println("Последний ключ (lastKey): " + scoreMap.lastKey());
        System.out.println("Все пары через entrySet():");
        for (Map.Entry<String, Integer> entry : scoreMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        // 8. Методом headSet() выводим всех игроков выше заданного
        Player target = new Player("Shadow", 1500);
        System.out.println("\n=== Пункт 8. Игроки, стоящие выше " + target + " (headSet) ===");
        SortedSet<Player> aboveTarget = leaderboard.headSet(target);
        for (Player player : aboveTarget) {
            System.out.println(player);
        }
    }
}