package VGUIT.Labs.OOP_6;

public class Ticket implements Comparable<Ticket> {
    private final int id;
    private final int priority; // от 1 до 5, где 1 — самый срочный

    public Ticket(int id, int priority) {
        if (priority < 1 || priority > 5) {
            throw new IllegalArgumentException("Приоритет должен быть от 1 до 5");
        }
        this.id = id;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(Ticket other) {
        int priorityCompare = Integer.compare(this.priority, other.priority);
        if (priorityCompare != 0) {
            return priorityCompare;
        }
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Заявка #" + id + " (приоритет: " + priority + ")";
    }
}