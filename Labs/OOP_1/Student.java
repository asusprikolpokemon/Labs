package VGUIT.Labs.OOP_1;
//ООП 1 З-1
public class Student {
    String name;
    double averGrade;

    public Student(String name, double averGrade) {
        this.name = name;
        this.averGrade = averGrade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", averGrade=" + averGrade +
                '}';
    }
}
