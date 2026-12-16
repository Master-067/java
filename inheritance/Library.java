import java.util.ArrayList;

class LibraryItem {

    static int count = 0;

    protected int id;
    protected String title;
    protected int year;

    LibraryItem() {
        count++;
    }

    LibraryItem(int id,String title,int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem item) {
        this(item.id,item.title,item.year);
    }

    double lateFee(int days) {
        return 0;
    }

    void display() {
        System.out.println("ID : " + id);
        System.out.println("Title : " + title);
        System.out.println("Year : " + year);
    }
}

class Book extends LibraryItem {

    String author;
    int pages;

    Book(int id, String title, int year,String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    @Override
    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {

    int edition;
    boolean restricted;

    ReferenceBook(int id,String title,int year,String author,int pages,int edition,boolean restricted) {

        super(id,title,year,author,pages);
        this.edition = edition;
        this.restricted = restricted;
    }
    
    double lateFee(int days) {
        if (restricted) {
            return 0;
        }
        return super.lateFee(days);
    }
}

class Magazine extends LibraryItem {

    int issueNumber;
    String publisher;

    Magazine(int id,String title,int year,int issueNumber,String publisher) {

        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    @Override
    double lateFee(int days) {
        return days;
    }
}

public class Library {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items =new ArrayList<>();

        items.add(new Book(1,"Java Programming",2024,"James Gosling", 500));
        items.add(new Magazine(2,"Tech Monthly",2025,12,"ABC Publications"));
        items.add(new ReferenceBook(3,"Encyclopedia",2022,"Smith",900,5,true));
        
        for (LibraryItem item : items) {
            item.display();
            System.out.println("Late Fee (5 days) = ₹"+ item.lateFee(5));
            System.out.println();
        }
        System.out.println("Total Items Created = "+ LibraryItem.count);
    }
}