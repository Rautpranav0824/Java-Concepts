#  Library Book Management System

A console-based Library Management System built in Java as a Collections Framework practice project.

---

##  Project Structure

```
LibraryManagement/
├── Book.java       # Book model class
├── Library.java    # Core logic using Collections
└── Main.java       # Console menu & entry point (coming soon)
```

---

##  Collections Used

| Collection | Purpose |
|---|---|
| `HashMap<String, Book>` | Store and lookup books by ID |
| `HashSet<String>` | Track borrowed book IDs (no duplicates) |
| `ArrayList<Book>` | Search results |

---

##  Features

-  Add a new book
-  Display all books
-  Search book by ID
-  Borrow a book
-  Return a book
-  Display all borrowed books

---

##  How to Run

```bash
# Compile
javac *.java

# Run
java Main
```

---

##  Concepts Practiced

- Java Collections Framework (`HashMap`, `HashSet`, `ArrayList`)
- Object-Oriented Programming (Classes, Getters, Setters)
- Encapsulation
- Console I/O with `Scanner`

---

##  Built With

- Java (JDK 17+)
- No external libraries — pure Java

---

##  Status

>  In Progress — `Main.java` (menu system) coming soon!
