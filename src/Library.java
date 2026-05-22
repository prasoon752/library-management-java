package library;

import java.util.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// ===== LIBRARY CLASS - CORE DSA LOGIC =====
public class Library {

    // ===== DATA STRUCTURES USED =====
    private HashMap<Integer, Book> bookMap;         // O(1) book lookup by ID
    private HashMap<Integer, Student> studentMap;   // O(1) student lookup by roll no
    private LinkedList<String> transactionLog;      // transaction history (LinkedList)
    private Stack<String> undoStack;                // undo last action (Stack)
    private Queue<String> notificationQueue;        // pending notifications (Queue)
    private int nextBookId;
    private int nextRollNo;

    private static final double FINE_PER_DAY = 2.0; // ₹2 per day
    private static final int MAX_ISSUE_DAYS = 14;    // 2 weeks

    public Library() {
        bookMap = new HashMap<>();
        studentMap = new HashMap<>();
        transactionLog = new LinkedList<>();
        undoStack = new Stack<>();
        notificationQueue = new LinkedList<>();
        nextBookId = 1;
        nextRollNo = 1001;
        loadSampleData();
    }

    // ===== LOAD SAMPLE DATA =====
    private void loadSampleData() {
        addBook("The Alchemist", "Paulo Coelho", "Fiction");
        addBook("Clean Code", "Robert C. Martin", "Programming");
        addBook("Data Structures", "Mark Allen Weiss", "CS");
        addBook("Introduction to Algorithms", "CLRS", "CS");
        addBook("Atomic Habits", "James Clear", "Self-Help");
        addBook("Java Programming", "Herbert Schildt", "Programming");
        addBook("Design Patterns", "Gang of Four", "Programming");
        addBook("The Pragmatic Programmer", "David Thomas", "Programming");

        addStudent("Prasoon Kumar", "prasoon@gmail.com");
        addStudent("Rahul Sharma", "rahul@gmail.com");
        addStudent("Priya Singh", "priya@gmail.com");
    }

    // ===== BOOK OPERATIONS =====

    // Add book - HashMap insertion O(1)
    public void addBook(String title, String author, String genre) {
        Book book = new Book(nextBookId, title, author, genre);
        bookMap.put(nextBookId, book);
        String log = "Book Added: [" + nextBookId + "] " + title;
        transactionLog.addFirst(log); // LinkedList addFirst O(1)
        undoStack.push("ADD_BOOK:" + nextBookId); // Stack push O(1)
        nextBookId++;
        System.out.println("✅ Book added successfully! ID: " + (nextBookId - 1));
    }

    // Search book by title - Linear search O(n)
    public List<Book> searchByTitle(String keyword) {
        List<Book> results = new ArrayList<>();
        for (Book book : bookMap.values()) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    // Search book by author - Linear search O(n)
    public List<Book> searchByAuthor(String author) {
        List<Book> results = new ArrayList<>();
        for (Book book : bookMap.values()) {
            if (book.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    // Sort books by title - Uses Collections.sort (Merge Sort) O(n log n)
    public List<Book> getAllBooksSortedByTitle() {
        List<Book> books = new ArrayList<>(bookMap.values());
        books.sort(Comparator.comparing(Book::getTitle));
        return books;
    }

    // Sort books by ID - O(n log n)
    public List<Book> getAllBooksSortedById() {
        List<Book> books = new ArrayList<>(bookMap.values());
        books.sort(Comparator.comparingInt(Book::getId));
        return books;
    }

    // Binary search by book ID (on sorted list) - O(log n)
    public Book binarySearchById(int id) {
        List<Book> sortedBooks = getAllBooksSortedById();
        int left = 0, right = sortedBooks.size() - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (sortedBooks.get(mid).getId() == id) return sortedBooks.get(mid);
            else if (sortedBooks.get(mid).getId() < id) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }

    // ===== STUDENT OPERATIONS =====

    // Add student - HashMap insertion O(1)
    public void addStudent(String name, String email) {
        Student student = new Student(nextRollNo, name, email);
        studentMap.put(nextRollNo, student);
        transactionLog.addFirst("Student Added: " + name + " [Roll: " + nextRollNo + "]");
        nextRollNo++;
        System.out.println("✅ Student added! Roll No: " + (nextRollNo - 1));
    }

    // ===== ISSUE & RETURN =====

    // Issue book - O(1) with HashMap
    public void issueBook(int bookId, int rollNo) {
        Book book = bookMap.get(bookId);       // O(1) HashMap lookup
        Student student = studentMap.get(rollNo); // O(1) HashMap lookup

        if (book == null) { System.out.println("❌ Book not found!"); return; }
        if (student == null) { System.out.println("❌ Student not found!"); return; }
        if (!book.isAvailable()) { System.out.println("❌ Book already issued to: " + book.getIssuedTo()); return; }
        if (student.getIssuedBookIds().size() >= 3) { System.out.println("❌ Student already has 3 books (max limit)!"); return; }

        book.setAvailable(false);
        book.setIssuedTo(student.getName());
        book.setIssueDate(LocalDate.now().toString());
        student.addBook(bookId);

        String log = "ISSUED: Book [" + bookId + "] " + book.getTitle() + " → " + student.getName() + " on " + LocalDate.now();
        transactionLog.addFirst(log);
        undoStack.push("ISSUE:" + bookId + ":" + rollNo);
        notificationQueue.add("📧 Reminder set for " + student.getName() + " - return by " + LocalDate.now().plusDays(MAX_ISSUE_DAYS));

        System.out.println("✅ Book issued successfully!");
        System.out.println("   Return by: " + LocalDate.now().plusDays(MAX_ISSUE_DAYS));
    }

    // Return book & calculate fine - O(1)
    public void returnBook(int bookId, int rollNo) {
        Book book = bookMap.get(bookId);
        Student student = studentMap.get(rollNo);

        if (book == null) { System.out.println("❌ Book not found!"); return; }
        if (student == null) { System.out.println("❌ Student not found!"); return; }
        if (book.isAvailable()) { System.out.println("❌ Book is not issued!"); return; }

        // Calculate fine
        LocalDate issueDate = LocalDate.parse(book.getIssueDate());
        long daysHeld = ChronoUnit.DAYS.between(issueDate, LocalDate.now());
        double fine = 0;
        if (daysHeld > MAX_ISSUE_DAYS) {
            fine = (daysHeld - MAX_ISSUE_DAYS) * FINE_PER_DAY;
            student.addFine(fine);
            System.out.println("⚠️  Fine: ₹" + fine + " (" + (daysHeld - MAX_ISSUE_DAYS) + " days overdue)");
        }

        book.setAvailable(true);
        book.setIssuedTo(null);
        book.setIssueDate(null);
        student.removeBook(bookId);

        String log = "RETURNED: Book [" + bookId + "] " + book.getTitle() + " by " + student.getName() + (fine > 0 ? " | Fine: ₹" + fine : "");
        transactionLog.addFirst(log);
        undoStack.push("RETURN:" + bookId + ":" + rollNo);

        System.out.println("✅ Book returned successfully!");
        if (fine == 0) System.out.println("   No fine. Thank you!");
    }

    // ===== DISPLAY METHODS =====

    public void displayAllBooks() {
        System.out.println("\n" + "=".repeat(90));
        System.out.println("📚 ALL BOOKS IN LIBRARY");
        System.out.println("=".repeat(90));
        System.out.printf("| %-4s | %-30s | %-20s | %-15s | %-10s |%n", "ID", "Title", "Author", "Genre", "Status");
        System.out.println("-".repeat(90));
        List<Book> sorted = getAllBooksSortedById();
        if (sorted.isEmpty()) System.out.println("No books found.");
        else sorted.forEach(System.out::println);
        System.out.println("=".repeat(90));
        System.out.println("Total Books: " + bookMap.size());
    }

    public void displayAllStudents() {
        System.out.println("\n" + "=".repeat(85));
        System.out.println("👥 ALL STUDENTS");
        System.out.println("=".repeat(85));
        System.out.printf("| %-6s | %-20s | %-25s | %-9s | %-12s |%n", "Roll", "Name", "Email", "Books", "Fine");
        System.out.println("-".repeat(85));
        if (studentMap.isEmpty()) System.out.println("No students found.");
        else studentMap.values().forEach(System.out::println);
        System.out.println("=".repeat(85));
    }

    public void displayAvailableBooks() {
        System.out.println("\n📗 AVAILABLE BOOKS:");
        System.out.println("-".repeat(90));
        bookMap.values().stream()
                .filter(Book::isAvailable)
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }

    public void displayTransactionLog() {
        System.out.println("\n📋 RECENT TRANSACTIONS (Last 10):");
        System.out.println("-".repeat(60));
        transactionLog.stream().limit(10).forEach(t -> System.out.println("  → " + t));
    }

    public void displayNotifications() {
        System.out.println("\n🔔 PENDING NOTIFICATIONS:");
        System.out.println("-".repeat(60));
        if (notificationQueue.isEmpty()) System.out.println("  No pending notifications.");
        else notificationQueue.forEach(n -> System.out.println("  " + n));
    }

    public void displayStudentBooks(int rollNo) {
        Student student = studentMap.get(rollNo);
        if (student == null) { System.out.println("❌ Student not found!"); return; }
        System.out.println("\n📚 Books issued to: " + student.getName());
        System.out.println("-".repeat(60));
        if (student.getIssuedBookIds().isEmpty()) System.out.println("  No books currently issued.");
        else {
            for (int bookId : student.getIssuedBookIds()) {
                Book book = bookMap.get(bookId);
                if (book != null) System.out.println("  → [" + book.getId() + "] " + book.getTitle() + " (Issued: " + book.getIssueDate() + ")");
            }
        }
        System.out.println("  Total Fine: ₹" + student.getTotalFine());
    }

    // Getters for Main
    public HashMap<Integer, Book> getBookMap() { return bookMap; }
    public HashMap<Integer, Student> getStudentMap() { return studentMap; }
    public Stack<String> getUndoStack() { return undoStack; }
}
