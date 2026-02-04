import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

// Main GUI application
public class LibraryGUI {
    
    public static void main(String[] args) {
        // Create login window
        createLoginWindow();
    }
    
    // Login window
    static void createLoginWindow() {
        JFrame frame = new JFrame("Library Login");
        frame.setSize(350, 250);
        frame.setLayout(new FlowLayout());
        
        // Title
        JLabel title = new JLabel("Library System");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        
        // Username
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);
        
        // Password
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);
        
        // User type
        JLabel typeLabel = new JLabel("Login as:");
        String[] types = {"Librarian", "Member"};
        JComboBox<String> typeBox = new JComboBox<>(types);
        
        // Buttons
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton exitBtn = new JButton("Exit");
        
        // Login button action
        loginBtn.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            String userType = (String) typeBox.getSelectedItem();
            
            if (userType.equals("Librarian")) {
                if (username.equals("admin") && password.equals("admin123")) {
                    frame.dispose();
                    createAdminWindow();
                } else {
                    JOptionPane.showMessageDialog(frame, "Wrong admin credentials!");
                }
            } else { // Member
                if (LibraryBackend.checkMember(username, password)) {
                    frame.dispose();
                    createMemberWindow(username);
                } else {
                    JOptionPane.showMessageDialog(frame, "Wrong member credentials!");
                }
            }
        });
        
        // Register button action
        registerBtn.addActionListener(e -> {
            createRegisterWindow(frame);
        });
        
        // Exit button action
        exitBtn.addActionListener(e -> System.exit(0));
        
        // Add components to frame
        frame.add(title);
        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(typeLabel);
        frame.add(typeBox);
        frame.add(loginBtn);
        frame.add(registerBtn);
        frame.add(exitBtn);
        
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    // Registration window
    static void createRegisterWindow(JFrame parent) {
        JDialog dialog = new JDialog(parent, "Register Member", true);
        dialog.setSize(300, 200);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        
        dialog.add(new JLabel("Member ID:"));
        JTextField idField = new JTextField();
        dialog.add(idField);
        
        dialog.add(new JLabel("Name:"));
        JTextField nameField = new JTextField();
        dialog.add(nameField);
        
        dialog.add(new JLabel("Email:"));
        JTextField emailField = new JTextField();
        dialog.add(emailField);
        
        dialog.add(new JLabel("Password:"));
        JPasswordField passField = new JPasswordField();
        dialog.add(passField);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> {
            String id = idField.getText();
            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passField.getPassword());
            
            if (LibraryBackend.addMember(id, name, email, password)) {
                JOptionPane.showMessageDialog(dialog, "Registration successful!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Member ID already exists!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.add(saveBtn);
        dialog.add(cancelBtn);
        dialog.setVisible(true);
    }
    
    // Admin window
    static void createAdminWindow() {
        JFrame frame = new JFrame("Admin Dashboard");
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());
        
        // Title
        JLabel title = new JLabel("Admin Menu", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(title, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));
        
        JButton viewBooksBtn = new JButton("View All Books");
        JButton addBookBtn = new JButton("Add New Book");
        JButton viewMembersBtn = new JButton("View All Members");
        JButton logoutBtn = new JButton("Logout");
        
        viewBooksBtn.addActionListener(e -> showAllBooks());
        addBookBtn.addActionListener(e -> showAddBook());
        viewMembersBtn.addActionListener(e -> showAllMembers());
        logoutBtn.addActionListener(e -> {
            frame.dispose();
            createLoginWindow();
        });
        
        buttonPanel.add(viewBooksBtn);
        buttonPanel.add(addBookBtn);
        buttonPanel.add(viewMembersBtn);
        buttonPanel.add(logoutBtn);
        
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
    
    // Show all books
    static void showAllBooks() {
        JFrame frame = new JFrame("All Books");
        frame.setSize(500, 300);
        
        String[] columns = {"ID", "Title", "Author", "Available"};
        String[][] data = new String[Database.books.size()][4];
        
        for (int i = 0; i < Database.books.size(); i++) {
            data[i] = Database.books.get(i);
        }
        
        JTable table = new JTable(data, columns);
        JScrollPane scroll = new JScrollPane(table);
        
        frame.add(scroll);
        frame.setVisible(true);
    }
    
    // Add book window
    static void showAddBook() {
        JDialog dialog = new JDialog(new JFrame(), "Add Book", true);
        dialog.setSize(300, 200);
        dialog.setLayout(new GridLayout(4, 2, 10, 10));
        
        dialog.add(new JLabel("Book ID:"));
        JTextField idField = new JTextField();
        dialog.add(idField);
        
        dialog.add(new JLabel("Title:"));
        JTextField titleField = new JTextField();
        dialog.add(titleField);
        
        dialog.add(new JLabel("Author:"));
        JTextField authorField = new JTextField();
        dialog.add(authorField);
        
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> {
            if (LibraryBackend.addBook(idField.getText(),
                                    titleField.getText(),
                                    authorField.getText())) {
                JOptionPane.showMessageDialog(dialog, "Book added successfully!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Book ID already exists!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.add(saveBtn);
        dialog.add(cancelBtn);
        dialog.setVisible(true);
    }
    
    // Show all members
    static void showAllMembers() {
        JFrame frame = new JFrame("All Members");
        frame.setSize(500, 300);
        
        String[] columns = {"ID", "Name", "Email"};
        String[][] data = new String[Database.members.size()][3];
        
        for (int i = 0; i < Database.members.size(); i++) {
            String[] member = Database.members.get(i);
            data[i][0] = member[0]; // ID
            data[i][1] = member[1]; // Name
            data[i][2] = member[2]; // Email
        }
        
        JTable table = new JTable(data, columns);
        JScrollPane scroll = new JScrollPane(table);
        
        frame.add(scroll);
        frame.setVisible(true);
    }
    
    // Member window
    static void createMemberWindow(String memberId) {
        JFrame frame = new JFrame("Member Dashboard");
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());
        
        // Welcome message
        String memberName = "";
        for (String[] member : Database.members) {
            if (member[0].equals(memberId)) {
                memberName = member[1];
                break;
            }
        }
        
        JLabel welcome = new JLabel("Welcome, " + memberName + "!", SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(welcome, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 10, 10));
        
        JButton viewBooksBtn = new JButton("View Available Books");
        JButton borrowBtn = new JButton("Borrow a Book");
        JButton logoutBtn = new JButton("Logout");
        
        viewBooksBtn.addActionListener(e -> showAvailableBooks());
        borrowBtn.addActionListener(e -> showBorrowBook());
        logoutBtn.addActionListener(e -> {
            frame.dispose();
            createLoginWindow();
        });
        
        buttonPanel.add(viewBooksBtn);
        buttonPanel.add(borrowBtn);
        buttonPanel.add(logoutBtn);
        
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
    
    // Show available books
    static void showAvailableBooks() {
        JFrame frame = new JFrame("Available Books");
        frame.setSize(500, 300);
        
        ArrayList<String[]> availableBooks = LibraryBackend.getAvailableBooks();
        
        String[] columns = {"ID", "Title", "Author"};
        String[][] data = new String[availableBooks.size()][3];
        
        for (int i = 0; i < availableBooks.size(); i++) {
            String[] book = availableBooks.get(i);
            data[i][0] = book[0]; // ID
            data[i][1] = book[1]; // Title
            data[i][2] = book[2]; // Author
        }
        
        JTable table = new JTable(data, columns);
        JScrollPane scroll = new JScrollPane(table);
        
        frame.add(scroll);
        frame.setVisible(true);
    }
    
    // Borrow book window
    static void showBorrowBook() {
        JDialog dialog = new JDialog(new JFrame(), "Borrow Book", true);
        dialog.setSize(300, 150);
        dialog.setLayout(new FlowLayout());
        
        dialog.add(new JLabel("Enter Book ID:"));
        JTextField idField = new JTextField(10);
        dialog.add(idField);
        
        JButton borrowBtn = new JButton("Borrow");
        JButton cancelBtn = new JButton("Cancel");
        
        borrowBtn.addActionListener(e -> {
            if (LibraryBackend.borrowBook(idField.getText())) {
                JOptionPane.showMessageDialog(dialog, "Book borrowed successfully!");
                dialog.dispose();
            } else {
                JOptionPane.showMessageDialog(dialog, "Book not available!");
            }
        });
        
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        dialog.add(borrowBtn);
        dialog.add(cancelBtn);
        dialog.setVisible(true);
    }
}