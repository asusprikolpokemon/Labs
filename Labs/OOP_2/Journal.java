package VGUIT.Labs.OOP_2;
//ООП 2 З-2
import java.util.HashMap;

public class Journal {
    static void main(String[] args) {
        HashMap<String, Integer> journal = new HashMap<>();

        journal.put("Саша", 3);
        journal.put("Маша", 4);
        journal.put("Ваня", 3);
        journal.put("Петя", 5);
        journal.put("Вася", 2);

        String studentName = "Ваня";
        int grade = journal.get(studentName);
        System.out.println("Оценка студента " + studentName + ": " + grade);
    }
}
