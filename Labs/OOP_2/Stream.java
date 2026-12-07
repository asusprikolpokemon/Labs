package VGUIT.Labs.OOP_2;

import java.util.List;
//ООП 2 З-3
public class Stream {
    static void main(String[] args) {
        List<String> words = List.of("кот", "программирование", "java", "stream", "код", "алгоритм");
        List<String> result = words.stream()
                .filter(word -> word.length() > 4)
                .sorted()
                .toList();
        System.out.println(result);
    }
}
