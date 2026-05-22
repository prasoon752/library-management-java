package library;

import java.util.ArrayList;
import java.util.List;

// ===== STUDENT CLASS =====
public class Student {
    private int rollNo;
    private String name;
    private String email;
    private List<Integer> issuedBookIds; // list of book IDs issued
    private double totalFine;

    public Student(int rollNo, String name, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.issuedBookIds = new ArrayList<>();
        this.totalFine = 0.0;
    }

    // Getters & Setters
    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Integer> getIssuedBookIds() { return issuedBookIds; }
    public double getTotalFine() { return totalFine; }

    public void addBook(int bookId) { issuedBookIds.add(bookId); }
    public void removeBook(int bookId) { issuedBookIds.remove(Integer.valueOf(bookId)); }
    public void addFine(double fine) { totalFine += fine; }
    public void clearFine() { totalFine = 0.0; }

    @Override
    public String toString() {
        return String.format("| %-6d | %-20s | %-25s | Books: %-2d | Fine: ₹%-6.1f |",
                rollNo, name, email, issuedBookIds.size(), totalFine);
    }
}
