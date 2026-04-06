package midtermproject;

class Scissors extends GameMove {
    public Scissors() { this.moveName = "Scissors"; }
    
    @Override
    public int compare(GameMove other) {
        if (other instanceof Paper) return 1; //Win
        if (other instanceof Rock) return -1;//Loss
        return 0;//Tie
    }
}