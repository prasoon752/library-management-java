package library;

import java.util.*;

// ===== MAIN CLASS - MENU DRIVEN PROGRAM =====
public class Main {

    static Scanner sc = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {
        printWelcome();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getInt("Enter your choice: ");
            switch (choice) {
                case 1 -> bookMenu();
                case 2 -> studentMenu();
                case 3 -> issueReturnMenu();
                case 4 -> searchMenu();
                case 5 -> reportsMenu();
                case 6 -> { System.out.println("\n👋 Thank you for using Drip Library System! Goodbye!"); running = false; }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
        sc.close();
    }

    // ===== MENUS =====

    static void printWelcome() {
        System.out.println("\n" + "★".repeat(60));
        System.out.println("★                                                          ★");
        System.out.println("★        📚  LIBRARY MANAGEMENT SYSTEM  📚               ★");
        System.out.println("★         Built with Java + DSA (HashMap, LinkedList,     ★");
        System.out.println("★              Stack, Queue, Binary Search)               ★");
        System.out.println("★         By: Prasoon Kumar | Galgotias University        ★");
        System.out.println("★                                                          ★");
        System.out.println("★".repeat(60));
    }

    static void printMainMenu() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           📋 MAIN MENU");
        System.out.println("=".repeat(40));
        System.out.println("  1. 📚 Book Management");
        System.out.println("  2. 👥 Student Management");
        System.out.println("  3. 🔄 Issue / Return Book");
        System.out.println("  4. 🔍 Search");
        System.out.println("  5. 📊 Reports & Logs");
        System.out.println("  6. 🚪 Exit");
        System.out.println("=".repeat(40));
    }

    // ===== BOOK MENU =====
    static void bookMenu() {
        System.out.println("\n📚 BOOK MANAGEMENT");
        System.out.println("1. View All Books");
        System.out.println("2. View Available Books");
        System.out.println("3. Add New Book");
        System.out.println("4. Back");
        int ch = getInt("Choice: ");
        switch (ch) {
            case 1 -> library.displayAllBooks();
            case 2 -> library.displayAvailableBooks();
            case 3 -> {
                System.out.print("Enter Title: "); String title = sc.nextLine();
                System.out.print("Enter Author: "); String author = sc.nextLine();
                System.out.print("Enter Genre: "); String genre = sc.nextLine();
                library.addBook(title, author, genre);
            }
            case 4 -> {}
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ===== STUDENT MENU =====
    static void studentMenu() {
        System.out.println("\n👥 STUDENT MANAGEMENT");
        System.out.println("1. View All Students");
        System.out.println("2. Add New Student");
        System.out.println("3. View Student's Books");
        System.out.println("4. Back");
        int ch = getInt("Choice: ");
        switch (ch) {
            case 1 -> library.displayAllStudents();
            case 2 -> {
                System.out.print("Enter Name: "); String name = sc.nextLine();
                System.out.print("Enter Email: "); String email = sc.nextLine();
                library.addStudent(name, email);
            }
            case 3 -> {
                int roll = getInt("Enter Roll No: ");
                library.displayStudentBooks(roll);
            }
            case 4 -> {}
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ===== ISSUE / RETURN MENU =====
    static void issueReturnMenu() {
        System.out.println("\n🔄 ISSUE / RETURN");
        System.out.println("1. Issue Book to Student");
        System.out.println("2. Return Book");
        System.out.println("3. Back");
        int ch = getInt("Choice: ");
        switch (ch) {
            case 1 -> {
                library.displayAllBooks();
                int bookId = getInt("Enter Book ID to issue: ");
                library.displayAllStudents();
                int rollNo = getInt("Enter Student Roll No: ");
                library.issueBook(bookId, rollNo);
            }
            case 2 -> {
                int bookId = getInt("Enter Book ID to return: ");
                int rollNo = getInt("Enter Student Roll No: ");
                library.returnBook(bookId, rollNo);
            }
            case 3 -> {}
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ===== SEARCH MENU =====
    static void searchMenu() {
        System.out.println("\n🔍 SEARCH");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Author");
        System.out.println("3. Search by Book ID (Binary Search)");
        System.out.println("4. Back");
        int ch = getInt("Choice: ");
        switch (ch) {
            case 1 -> {
                System.out.print("Enter title keyword: ");
                String keyword = sc.nextLine();
                List<Book> results = library.searchByTitle(keyword);
                if (results.isEmpty()) System.out.println("❌ No books found!");
                else {
                    System.out.println("\n✅ Found " + results.size() + " book(s):");
                    results.forEach(System.out::println);
                }
            }
            case 2 -> {
                System.out.print("Enter author name: ");
                String author = sc.nextLine();
                List<Book> results = library.searchByAuthor(author);
                if (results.isEmpty()) System.out.println("❌ No books found!");
                else {
                    System.out.println("\n✅ Found " + results.size() + " book(s):");
                    results.forEach(System.out::println);
                }
            }
            case 3 -> {
                int id = getInt("Enter Book ID: ");
                Book book = library.binarySearchById(id);
                if (book == null) System.out.println("❌ Book not found!");
                else { System.out.println("✅ Book found:"); System.out.println(book); }
            }
            case 4 -> {}
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // ===== REPORTS MENU =====
    static void reportsMenu() {
        System.out.println("\n📊 REPORTS & LOGS");
        System.out.println("1. Transaction Log");
        System.out.println("2. Notifications Queue");
        System.out.println("3. Books Sorted by Title");
        System.out.println("4. DSA Info (Data Structures Used)");
        System.out.println("5. Back");
        int ch = getInt("Choice: ");
        switch (ch) {
            case 1 -> library.displayTransactionLog();
            case 2 -> library.displayNotifications();
            case 3 -> {
                System.out.println("\n📚 Books sorted by title (Merge Sort O(n log n)):");
                System.out.println("-".repeat(90));
                library.getAllBooksSortedByTitle().forEach(System.out::println);
            }
            case 4 -> printDSAInfo();
            case 5 -> {}
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    static void printDSAInfo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🧠 DATA STRUCTURES USED IN THIS PROJECT");
        System.out.println("=".repeat(60));
        System.out.println("1. HashMap     → Book & Student lookup      O(1)");
        System.out.println("2. LinkedList  → Transaction log            O(1) insert");
        System.out.println("3. Stack       → Undo last action           O(1) push/pop");
        System.out.println("4. Queue       → Notification system        O(1) enqueue");
        System.out.println("5. ArrayList   → Search results             O(n)");
        System.out.println("6. Binary Search → Find book by ID         O(log n)");
        System.out.println("7. Merge Sort  → Sort books by title        O(n log n)");
        System.out.println("=".repeat(60));
    }

    // ===== HELPER =====
    static int getInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a number: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
}
