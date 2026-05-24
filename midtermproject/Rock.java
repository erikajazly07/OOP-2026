package midtermproject;

class Rock extends GameMove { // (rock paper scissors classes) inherit the 'moveName' and the 'compare' method from the parent.
    public Rock() { this.moveName = "Rock"; }
    
    @Override
    public int compare(GameMove other) { //(polymorphism)
        if (other instanceof Scissors) return 1; // Win
        if (other instanceof Paper) return -1;   // Loss
        return 0;                                // Tie
    }
}
