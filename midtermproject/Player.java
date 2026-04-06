package midtermproject;

public class Player {
    // Private variables to keep data safe (encapsulation)
    private String name;
    private int score;
    private GameMove currentMove;

    public Player(String name) {
        this.name = name;
        this.score = 0;
    }

    // getters and setters
    public String getName() { return name; }
    public int getScore() { return score; }
    
    public void setMove(GameMove m) { this.currentMove = m; }
    public GameMove getMove() { return currentMove; }

    public void addPoint() {
        this.score++;
    }
}