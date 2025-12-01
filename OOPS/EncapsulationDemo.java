import java.util.List;
import java.util.ArrayList;

class Book {
    private List<Boolean> isAvailable;
    private List<String> authors;
    private List<String> titles;

    public Book(List<String> titles, List<String> authors, List<Boolean> isAvailable) {
        this.titles = new ArrayList<>(titles);
        this.authors = new ArrayList<>(authors);
        this.isAvailable = new ArrayList<>(isAvailable);
    }

    public void borrowBook(String bookName) {
        for (int i = 0; i < titles.size(); i++) {
            if (titles.get(i).equals(bookName)) {
                isAvailable.set(i, false);
                System.out.println("Book borrowed successfully: " + bookName);
            
                return;
            }
        }
        System.out.println("Book not found: " + bookName);
    }

    public void returnBook(String bookName) {
        for (int i = 0; i < titles.size(); i++) {
            if (titles.get(i).equals(bookName)) {
                isAvailable.set(i, true);
                System.out.println("Book returned successfully: " + bookName);
                return;
            }
        }
        System.out.println("Book not found: " + bookName);
    }

    public void checkAvailability(String bookName) {
        for (int i = 0; i < titles.size(); i++) {
            if (titles.get(i).equals(bookName)) {
                boolean available = isAvailable.get(i);
                String status = available ? "available" : "not available";
                System.out.println("Book '" + bookName + "' is " + status);
                return;
            }
        }
        System.out.println("Book not found: " + bookName);
    }

    // Helper method to get all books with their status
    public void listAllBooks() {
        System.out.println("\n--- Library Catalog ---");
        for (int i = 0; i < titles.size(); i++) {
            String status = isAvailable.get(i) ? "Available" : "Borrowed";
            System.out.printf("Title: %-30s | Author: %-25s | Status: %s%n", 
                titles.get(i), authors.get(i), status);
        }
        System.out.println("----------------------\n");
    }
}

public class EncapsulationDemo {
    public static void main(String[] args) {
        // Initialize book data
        List<String> titles = List.of(
            "Sherlock_Holmes", 
            "Frankenstein", 
            "King_Arthur_and_the_Round_Table", 
            "Treasure_Island"
        );
        
        List<String> authors = List.of(
            "Arthur_Conan_Doyle", 
            "Mary_Shelley", 
            "Roger_Lancelyn_Green", 
            "Robert_Louis_Stevenson"
        );

        List<Boolean> available = new ArrayList<>(List.of(false, true, false, false));

        // Create library instance
        Book library = new Book(titles, authors, available);
        
        // Demo the functionality
        library.listAllBooks();
        
        // Test borrowing a book
        System.out.println("--- Testing book borrowing ---");
        library.borrowBook("Frankenstein");
        library.borrowBook("Nonexistent_Book");
        
        // Test returning a book
        System.out.println("\n--- Testing book returning ---");
        library.returnBook("Sherlock_Holmes");
        library.returnBook("Nonexistent_Book");
        
        // Check availability
        System.out.println("\n--- Checking book availability ---");
        library.checkAvailability("Frankenstein");
        library.checkAvailability("Treasure_Island");
        
        // Show final status
        System.out.println("\n--- Final book status ---");
        library.listAllBooks();
    }
}
