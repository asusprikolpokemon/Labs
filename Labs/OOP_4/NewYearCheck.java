package VGUIT.Labs.OOP_4;

//УДАЛИТЬ КОМЕНТАРИИ ПЕРЕД ЗАЩИТОЙ!!!!
//ООП 4 З-2

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class NewYearCheck {
    public static void main(String[] args) {
        // 1. Получаем текущую дату
        LocalDate today = LocalDate.now();

        // 2. Создаем дату 31 декабря текущего года
        LocalDate newYearEve = LocalDate.of(today.getYear(), 12, 31);
        // Альтернативный вариант: LocalDate newYearEve = today.withMonth(12).withDayOfMonth(31);

        // 3. Сравниваем текущую дату с новогодней
        if (today.isEqual(newYearEve)) {
            System.out.println("Ура! Сегодня 31 декабря — праздник наступил!");
        } else if (today.isBefore(newYearEve)) {
            long daysLeft = ChronoUnit.DAYS.between(today, newYearEve);
            System.out.println("Праздник ещё не наступил. До 31 декабря осталось дней: " + daysLeft);
        } else {
            System.out.println("Праздник в этом году уже прошёл.");
        }
    }
}
