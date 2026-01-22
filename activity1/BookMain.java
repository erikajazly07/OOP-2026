package activity1;

public class BookMain {
    public static void main(String[] args) {

        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 1925);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", "9780061120084", 1960);
        Book book3 = new Book("1984", "George Orwell", "9780451524935", 1949);
        Book book4 = new Book("Pride and Prejudice", "Jane Austen", "9780141439518", 1813);

        book1.printBookInfo();
        book2.printBookInfo();
        book3.printBookInfo();
        book4.printBookInfo();
    }
}
