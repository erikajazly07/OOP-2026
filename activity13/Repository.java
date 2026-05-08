package activity13;

import java.util.ArrayList;
import java.util.List;

// [TASK 2]: The Generic Storage
public class Repository<T> {
    private List<T> items; // Use an ArrayList to store items

    public Repository() {
        this.items = new ArrayList<>(); // Initialize the list
    }

    public void add(T item) { items.add(item); } // Adds item to list

    public T get(int index) { return items.get(index); } // Returns item at index

    public List<T> getAll() { return items; } // Returns the entire list

    public int size() { return items.size(); } // Returns the number of items
}