class Book {
    String isbn;
    String title;
    double price;

    public Book(String isbn, String title, double price) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Price: $" + price);
    }
}

public class BookDetails {
    public static void main(String[] args) {
        Book book1 = new Book("432-0134678910", "It Ends With Us", 700.00);
        Book book2 = new Book("432-1098765432", "It Starts With Us", 1000.00);

        book1.displayDetails();
        book2.displayDetails();
    }
}