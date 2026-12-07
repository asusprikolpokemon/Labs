package VGUIT.Labs.OOP_7;

public class Student {
    private final String name;
    private final String group;
    private final int grade; // от 1 до 5

    public Student(String name, String group, int grade) {
        if (grade < 1 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть от 1 до 5");
        }
        this.name = name;
        this.group = group;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (группа " + group + ", оценка: " + grade + ")";
    }
}