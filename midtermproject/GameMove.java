package midtermproject;

// [ABSTRACTION]: A simple base for all moves
abstract class GameMove {
    protected String moveName;

    public String getMoveName() {
        return moveName;
    }

    // [POLYMORPHISM]: Every move will use this to see if it beats another
    public abstract int compare(GameMove other);
}