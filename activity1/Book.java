package activity1;

public class Book {
    String title;
    String author;
    String isbn;
    int publicationDate;

    public static int numberOfBooksCreated = 0;

    public Book(String title, String author, String isbn, int publicationDate) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationDate = publicationDate;
        numberOfBooksCreated++;
    }

    public void printBookInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Publication Date: " + publicationDate);
        System.out.println("Books Created:" + numberOfBooksCreated);
        System.out.println("------------------------");
    }
}