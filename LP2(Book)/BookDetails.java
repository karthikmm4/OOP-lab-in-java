import java.sql.SQLOutput;

class Book {
    int bookID;
    String title;
    String author;
    double price;

    static int count = 0;

    Book(int id, String t, String a, double p) {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs." + price);
    }


    void search(int id) {
        if (bookID == id) {
            System.out.println("Book found using ID:");
            display();
        }
    }


    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book found using Title:");
            display();
        }
    }


    Book costlier(Book b) {
        if (this.price > b.price) {
            return this;
        } else {
            return b;
        }
    }

    static void totalBooks() {
        System.out.println("Total Books Created: " + count);
    }
}

public class BookDetails {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);

        System.out.println("All Book Details");

        b1.display();
        b2.display();

        System.out.println("\nSearching by Book ID:");
        b1.search(101);

        System.out.println("\nSearching by Title:");
        b2.search("Python");

        System.out.println("\nCostlier Book:");

        Book result = b1.costlier(b2);
        result.display();

        Book.totalBooks();
        System.out.println("Karthik M M");
        System.out.println("1WN25CS105");
    }
}
