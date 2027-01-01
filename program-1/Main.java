class Book {
    String title;
    String author;
    double price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterised Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded Constructor (Two Parameters)
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    // Method to display book details
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

// Driver Class
public class Main {
    public static void main(String[] args) {

        // Calling Default Constructor
        Book b1 = new Book();

        // Calling Parameterised Constructor
        Book b2 = new Book("full stack developement", "louis", 250.0);

        // Calling Overloaded Constructor
        Book b3 = new Book("Python advanced", "lewis");

        // Displaying book details
        b1.display();
        b2.display();
        b3.display();
    }
}

