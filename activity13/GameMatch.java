package activity13;

public class GameMatch {
    private String player1;
    private String player2;
    private String winner;
    private String score;

    public GameMatch(String p1, String p2, String winner, String score) {
        this.player1 = p1;
        this.player2 = p2;
        this.winner = winner;
        this.score = score;
    }

    @Override
    public String toString() {
        return "Match: " + player1 + " vs " + player2 + 
               " | Winner: " + winner + " | Final Score: " + score;
    }
}