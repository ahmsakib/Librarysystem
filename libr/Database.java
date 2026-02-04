import java.util.*;

// Simple database with models
public class Database {
    // Store books: [id, title, author, available]
    public static ArrayList<String[]> books = new ArrayList<>();
    
    // Store members: [id, name, email, password]
    public static ArrayList<String[]> members = new ArrayList<>();
    
    // Initialize with sample data
    static {
        // Add sample books
        books.add(new String[]{"B001", "Java Programming", "James Gosling", "Yes"});
        books.add(new String[]{"B002", "Data Structures", "Robert Lafore", "Yes"});
        books.add(new String[]{"B003", "Harry Potter", "J.K. Rowling", "Yes"});
        
        // Add sample members
        members.add(new String[]{"M001", "John Doe", "john@email.com", "123"});
        members.add(new String[]{"M002", "Jane Smith", "jane@email.com", "456"});
    }
}