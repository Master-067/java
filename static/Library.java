class Book {
    String isbn;
    String title;
    String author;

    static int count = 0;

    static {
        System.out.println("Library System Ready");
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;

        count++;
    }

    void display() {
        System.out.println(isbn + " " + title + " " + author);
    }

    static void totalBooks() {
        System.out.println("Total Books: " + count);
    }
}

public class Library {
    public static void main(String[] args) {
        Book b1 = new Book("ISBN101", "Java", "James");
        Book b2 = new Book("ISBN102", "Python", "Guido");
        Book b3 = new Book("ISBN103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        Book.totalBooks();
    }
}