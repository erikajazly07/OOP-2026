package midtermproject;

class Paper extends GameMove {
    public Paper() { this.moveName = "Paper"; }
    
    @Override
    public int compare(GameMove other) {
        if (other instanceof Rock) return 1; //Win
        if (other instanceof Scissors) return -1; //Loss
        return 0; //Tie
    }
}
