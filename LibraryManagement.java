import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean issued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.issued = false;
    }
}

public class LibraryManagement {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search Book");
            System.out.println("5. Display All Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch(choice){
                case 1 -> addBook();
                case 2 -> issueBook();
                case 3 -> returnBook();
                case 4 -> searchBook();
                case 5 -> displayBooks();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while(choice != 6);
    }

    // Add book
    static void addBook() {
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author name: ");
        String author = sc.nextLine();
        books.add(new Book(title, author));
        System.out.println("Book added successfully!");
    }

    // Issue book
    static void issueBook() {
        System.out.print("Enter book title to issue: ");
        String title = sc.nextLine();
        for(Book b : books) {
            if(b.title.equalsIgnoreCase(title)) {
                if(!b.issued) {
                    b.issued = true;
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Return book
    static void returnBook() {
        System.out.print("Enter book title to return: ");
        String title = sc.nextLine();
        for(Book b : books) {
            if(b.title.equalsIgnoreCase(title)) {
                if(b.issued) {
                    b.issued = false;
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Search book
    static void searchBook() {
        System.out.print("Enter book title to search: ");
        String title = sc.nextLine();
        for(Book b : books) {
            if(b.title.equalsIgnoreCase(title)) {
                System.out.println("Found Book: " + b.title + " by " + b.author +
                        " | Status: " + (b.issued ? "Issued" : "Available"));
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Display all books
    static void displayBooks() {
        System.out.println("\n--- All Books ---");
        for(Book b : books) {
            System.out.println("Title: " + b.title + " | Author: " + b.author +
                    " | Status: " + (b.issued ? "Issued" : "Available"));
        }
        if(books.isEmpty()) System.out.println("No books in library.");
    }
}
