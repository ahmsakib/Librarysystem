import java.util.*;

// Backend logic
public class LibraryBackend {
    
    // Check if member exists and password matches
    public static boolean checkMember(String id, String password) {
        for (String[] member : Database.members) {
            if (member[0].equals(id) && member[3].equals(password)) {
                return true;
            }
        }
        return false;
    }
    
    // Add new member
    public static boolean addMember(String id, String name, String email, String password) {
        // Check if ID already exists
        for (String[] member : Database.members) {
            if (member[0].equals(id)) {
                return false;
            }
        }
        
        // Add new member
        Database.members.add(new String[]{id, name, email, password});
        return true;
    }
    
    // Add new book
    public static boolean addBook(String id, String title, String author) {
        // Check if book ID already exists
        for (String[] book : Database.books) {
            if (book[0].equals(id)) {
                return false;
            }
        }
        
        // Add new book (available by default)
        Database.books.add(new String[]{id, title, author, "Yes"});
        return true;
    }
    
    // Get all books
    public static ArrayList<String[]> getAllBooks() {
        return Database.books;
    }
    
    // Get available books
    public static ArrayList<String[]> getAvailableBooks() {
        ArrayList<String[]> available = new ArrayList<>();
        for (String[] book : Database.books) {
            if (book[3].equals("Yes")) {
                available.add(book);
            }
        }
        return available;
    }
    
    // Get all members
    public static ArrayList<String[]> getAllMembers() {
        return Database.members;
    }
    
    // Borrow a book
    public static boolean borrowBook(String bookId) {
        for (String[] book : Database.books) {
            if (book[0].equals(bookId) && book[3].equals("Yes")) {
                book[3] = "No"; // Mark as borrowed
                return true;
            }
        }
        return false;
    }
}