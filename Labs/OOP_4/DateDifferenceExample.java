package VGUIT.Labs.OOP_4;

//УДАЛИТЬ КОМЕНТАРИИ ПЕРЕД ЗАЩИТОЙ!!!
//ООП 4 З-3

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateDifferenceExample {
    public static void main(String[] args) {
        // 1. Создаем две произвольные даты
        LocalDate startDate = LocalDate.of(2024, 3, 15);
        LocalDate endDate = LocalDate.of(2026, 5, 20);

        // 2. Вычисляем точное общее количество дней через ChronoUnit.DAYS
        long totalDays = ChronoUnit.DAYS.between(startDate, endDate);
        System.out.println("Точное количество дней между событиями: " + totalDays);

    }
}