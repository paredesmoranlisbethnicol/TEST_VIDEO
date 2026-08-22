package ejercicio3;

public class ScoreBoard {

    private int ties;
    private int wins;
    private int losses;

    public ScoreBoard() {
        ties = 0;
        wins = 0;
        losses = 0;
    }

    public int getTies() {
        return ties;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void incrementTies() {
        ties++;
    }

    public void incrementWins() {
        wins++;
    }

    public void incrementLosses() {
        losses++;
    }
}
