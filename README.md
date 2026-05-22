# 📚 Library Management System — Java + DSA

A full-featured console-based Library Management System built in Java, demonstrating core Data Structures & Algorithms concepts used in placement interviews.

![Java](https://img.shields.io/badge/Java-17+-orange?style=flat-square&logo=java)
![DSA](https://img.shields.io/badge/DSA-HashMap%20%7C%20Stack%20%7C%20Queue%20%7C%20LinkedList-blue?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)

---

## 📌 Overview

This project simulates a real-world Library Management System where students can issue and return books, fines are calculated automatically, and all operations are powered by core DSA concepts.

> 💡 Built for placement preparation at Galgotias University by Prasoon Kumar

---

## 🧠 Data Structures Used

| Data Structure | Where Used | Time Complexity |
|----------------|------------|-----------------|
| **HashMap** | Book & Student lookup by ID | O(1) |
| **LinkedList** | Transaction log history | O(1) insert |
| **Stack** | Undo last action | O(1) push/pop |
| **Queue** | Notification/reminder system | O(1) enqueue |
| **ArrayList** | Search results list | O(n) |
| **Binary Search** | Find book by ID | O(log n) |
| **Merge Sort** | Sort books by title | O(n log n) |

---

## ✨ Features

- 📚 **Book Management** — Add, view, search books
- 👥 **Student Management** — Register students, view issued books
- 🔄 **Issue & Return** — Issue books, return with fine calculation
- 🔍 **Search** — By title, author, or binary search by ID
- 💰 **Fine System** — ₹2/day after 14 days
- 📋 **Transaction Log** — Full history using LinkedList
- 🔔 **Notification Queue** — Return reminders using Queue
- 📊 **Reports** — Sorted book list, DSA info panel
- ↩️ **Undo Stack** — Track last actions using Stack

---

## 🏗️ Project Structure

```
library-management/
├── src/
│   ├── Book.java        # Book entity class
│   ├── Student.java     # Student entity class
│   ├── Library.java     # Core DSA logic & operations
│   └── Main.java        # Menu-driven main program
└── README.md
```

---

## 🚀 How to Run

### Option 1 — Using Terminal

```bash
# Clone the repo
git clone https://github.com/prasoon752/library-management.git
cd library-management/src

# Compile
javac -d . *.java

# Run
java library.Main
```

### Option 2 — Using VS Code
1. Install **Extension Pack for Java** in VS Code
2. Open the `src` folder
3. Open `Main.java`
4. Click the **▶ Run** button

### Option 3 — Using IntelliJ IDEA
1. Open project in IntelliJ
2. Right click `Main.java` → **Run 'Main.main()'**

---

## 📸 Sample Output

```
★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★
★        📚  LIBRARY MANAGEMENT SYSTEM  📚                        ★
★         Built with Java + DSA (HashMap, LinkedList,             ★
★              Stack, Queue, Binary Search)                        ★
★         By: Prasoon Kumar | Galgotias University                ★
★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★★

========================================
           📋 MAIN MENU
========================================
  1. 📚 Book Management
  2. 👥 Student Management
  3. 🔄 Issue / Return Book
  4. 🔍 Search
  5. 📊 Reports & Logs
  6. 🚪 Exit
========================================
```

---

## 🔧 Key Algorithms Explained

### 1. Binary Search (Book lookup by ID)
```java
int left = 0, right = sortedBooks.size() - 1;
while (left <= right) {
    int mid = (left + right) / 2;
    if (sortedBooks.get(mid).getId() == id) return sortedBooks.get(mid);
    else if (sortedBooks.get(mid).getId() < id) left = mid + 1;
    else right = mid - 1;
}
```

### 2. Fine Calculation
```java
long daysHeld = ChronoUnit.DAYS.between(issueDate, LocalDate.now());
double fine = (daysHeld > 14) ? (daysHeld - 14) * 2.0 : 0;
```

### 3. HashMap O(1) Lookup
```java
Book book = bookMap.get(bookId);       // O(1)
Student student = studentMap.get(rollNo); // O(1)
```

---

## 👤 Author

**Prasoon Kumar**
B.Tech CSE · Galgotias University, Greater Noida
GitHub: [@prasoon752](https://github.com/prasoon752)

---

## 📄 License

MIT License — free to use for educational purposes.
