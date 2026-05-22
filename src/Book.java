package library;

// ===== BOOK CLASS =====
public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable;
    private String issuedTo; // student name
    private String issueDate;

    public Book(int id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
        this.issuedTo = null;
        this.issueDate = null;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return isAvailable; }
    public String getIssuedTo() { return issuedTo; }
    public String getIssueDate() { return issueDate; }

    public void setAvailable(boolean available) { isAvailable = available; }
    public void setIssuedTo(String student) { issuedTo = student; }
    public void setIssueDate(String date) { issueDate = date; }

    @Override
    public String toString() {
        return String.format("| %-4d | %-30s | %-20s | %-15s | %-10s |",
                id, title, author, genre,
                isAvailable ? "Available" : "Issued");
    }
}
