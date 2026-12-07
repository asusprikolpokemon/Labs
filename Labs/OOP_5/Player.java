package VGUIT.Labs.OOP_5;

public class Player implements Comparable<Player> {
    private final String nick;
    private final int score;

    public Player(String nick, int score) {
        this.nick = nick;
        this.score = score;
    }

    public String getNick() {
        return nick;
    }

    public int getScore() {
        return score;
    }

    @Override
    public int compareTo(Player other) {
        // Сначала сортируем по убыванию очков
        int scoreCompare = Integer.compare(other.score, this.score);
        if (scoreCompare != 0) {
            return scoreCompare;
        }
        // При равных очках — по никнейму в алфавитном порядке
        return this.nick.compareTo(other.nick);
    }

    @Override
    public String toString() {
        return nick + " (" + score + ")";
    }
}
