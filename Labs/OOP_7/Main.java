package VGUIT.Labs.OOP_7;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // 1. Заполняем изменяемый List<Student> 8 студентами из 3 групп
        List<Student> students = new ArrayList<>();
        students.add(new Student("Виктор", "ИТ-102", 4));
        students.add(new Student("Анна", "ИТ-101", 5));
        students.add(new Student("Жанна", "ИТ-103", 5));
        students.add(new Student("Борис", "ИТ-101", 3));
        students.add(new Student("Ксения", "ИТ-102", 3));
        students.add(new Student("Дарья", "ИТ-102", 2));
        students.add(new Student("Игорь", "ИТ-103", 2));
        students.add(new Student("Евгений", "ИТ-101", 4));

        // 2. Вывести список методом forEach() с лямбда-выражением
        System.out.println("=== Пункт 2. Исходный список студентов ===");
        students.forEach(s -> System.out.println("  " + s));

        // 3. Отфильтровать студентов с оценкой не ниже 4 и собрать в новый список
        System.out.println("\n=== Пункт 3. Студенты с оценкой не ниже 4 ===");
        List<Student> goodStudents = students.stream()
                .filter(s -> s.getGrade() >= 4)
                .collect(Collectors.toList());
        goodStudents.forEach(s -> System.out.println("  " + s));

        // 4. Имена всех студентов, отсортированные по алфавиту, одной строкой
        System.out.println("\n=== Пункт 4. Имена всех студентов по алфавиту ===");
        String sortedNames = students.stream()
                .map(Student::getName)
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println("  " + sortedNames);

        // 5. Средняя оценка с помощью mapToInt().average()
        System.out.println("\n=== Пункт 5. Средняя оценка ===");
        double averageGrade = students.stream()
                .mapToInt(Student::getGrade)
                .average()
                .orElse(0.0);
        System.out.println("  Средний балл: " + averageGrade);

        // 6. anyMatch() (есть ли отличник) и count() (сколько оценок ниже 3)
        System.out.println("\n=== Пункт 6. Проверки anyMatch() и count() ===");
        boolean hasExcellent = students.stream()
                .anyMatch(s -> s.getGrade() == 5);
        long belowThreeCount = students.stream()
                .filter(s -> s.getGrade() < 3)
                .count();
        System.out.println("  Есть ли среди студентов отличник (оценка 5): " + hasExcellent);
        System.out.println("  Количество студентов с оценкой ниже 3: " + belowThreeCount);

        // 7. Группировка по группам через Collectors.groupingBy()
        System.out.println("\n=== Пункт 7. Группировка студентов по группам ===");
        Map<String, List<Student>> byGroup = students.stream()
                .collect(Collectors.groupingBy(Student::getGroup));
        byGroup.forEach((group, groupStudents) -> {
            System.out.println("  Группа " + group + ": " + groupStudents);
        });

        // 8. Удалить студентов с оценкой ниже 3 методом removeIf() из исходного списка
        System.out.println("\n=== Пункт 8. Удаление студентов с оценкой ниже 3 (removeIf) ===");
        students.removeIf(s -> s.getGrade() < 3);
        System.out.println("  Список после удаления:");
        students.forEach(s -> System.out.println("  " + s));
        System.out.println("  Пояснение: потоки (Stream) не изменяют исходную коллекцию, а создают новые данные; removeIf() — метод самого списка, который меняет его на месте.");
    }
}