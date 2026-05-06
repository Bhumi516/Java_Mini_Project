# Project Report: Professional Library Management System

An elegant, secure, and interactive Library Management System built using **Java Swing** and custom 2D graphics.

---

## 1. Executive Summary
The **Library Management System** is a lightweight, premium-tier desktop application designed to streamline library inventory control, book tracking, and administrative access. Built with **Java (Swing & AWT)**, it features a modern **glassmorphism-inspired** login panel, an interactive visual statistics dashboard, a search engine, and automatic persistent CSV storage. 

Unlike standard, generic Swing applications, this system prioritizes premium user experience (UX) and visual polish—incorporating customized graphics rendering, a customized donut-style distribution chart, color-coded tabular states, right-click context menus, and double-click shortcuts.

---

## 2. Project Architecture & Design Pattern
The project implements a clean **Model-View-Controller (MVC) adjacent** structure, cleanly separating data objects, application business logic, and UI elements:

```mermaid
graph TD
    Launcher[Launcher.java] -->|Launches| LoginGUI[LoginGUI.java]
    LoginGUI -->|Authenticates| MainGUI[MainGUI.java]
    MainGUI -->|Controls & Queries| Library[Library.java]
    Library -->|Manages List of| Book[Book.java]
    Library -->|Loads/Saves| CSV[(library_data.csv)]
    MainGUI -->|Queries| Book
```

### Architectural Components
1. **Model (Data Layer)**: 
   - `Book.java`: Models a book item with its unique ID, title, author, and status.
   - `User.java`: Models user identity attributes for administrative or customer profiles.
2. **Controller (Logic & Data Access Layer)**:
   - `Library.java`: Manages the collection of books. Orchestrates CSV file read/write operations, logic for additions, deletions, book issues, returns, search algorithms, and metadata calculations.
3. **View (Presentation Layer)**:
   - `LoginGUI.java`: Secure, highly-aesthetic administrative login prompt with custom gradients, anti-aliased rounded textfields, and real-time status badges.
   - `MainGUI.java`: Dashboard metrics cards, custom pie charts, right-click contextual inventory tables, and search controls.
   - `Launcher.java`: Application bootstrap class. Sets system look-and-feel and executes on the Swing Event Dispatch Thread (EDT).

---

## 3. Module & Class Breakdown

### 3.1 `Book.java`
Represents the core entity. It stores attributes and implements standard getter/setter interfaces.
- **Attributes**:
  - `bookId` (int): Unique identifier.
  - `title` (String): Title of the book.
  - `author` (String): Author of the book.
  - `isAvailable` (boolean): Flag indicating if the book is physically on the shelf.
- **Method Highlights**: Standard constructors, property mutators, and a clean `toString()` override for diagnostic printouts.

### 3.2 `User.java`
Encapsulates basic metadata for library members or personnel.
- **Attributes**:
  - `userId` (int): Member identifier.
  - `name` (String): User's name.

### 3.3 `Library.java` (The Logic Engine)
Handles internal state representation via an `ArrayList<Book>` and synchronizes all operational modifications to local persistent storage.
- **Key Methods**:
  - `addBook(Book book)`: Appends a book and automatically saves changes.
  - `deleteBook(int id)`: Removes a book matching the ID; returns deletion status.
  - `issueBook(int id)`: Sets a book's availability to `false` if currently available.
  - `returnBook(int id)`: Sets a book's availability to `true` if currently issued.
  - `searchBook(String query)`: Conducts a search by ID (exact) or partial case-insensitive title search.
  - `loadData()` / `saveData()`: Facilitates robust stream-based file operations with `BufferedReader` and `BufferedWriter` pointing to `library_data.csv`.

### 3.4 `LoginGUI.java` (Premium Glassmorphism Portal)
Sets a high visual standard immediately upon application launch. It is undecorated and uses a soft-rounded rectangular canvas with anti-aliasing.
- **Premium GUI Innovations**:
  - **Custom Canvas Drawing**: Uses a `Graphics2D` repaint loop to paint a rich, deep midnight gradient (`#0F2027` to `#2C5364`) and abstract decorative background bubbles.
  - **Ghosting-Free Rounded Inputs**: Implements custom `RoundedTextField` and `RoundedPasswordField` components overriding component painting to eliminate border and background rendering artifacts.
  - **Real-Time Database Status Badge**: Displays the current available books count on the login screen, allowing administrators to verify system status *before* authentication.
  - **Secure Action Handlers**: Validates administrative credentials (`admin` / `admin123`) with smooth feedback transitions. Includes automatic Enter keyboard key bindings for quick login.

### 3.5 `MainGUI.java` (Management Dashboard)
The primary administrative console, organized inside a 3-tab modern workspace layout:
1. **Dashboard Tab**:
   - **Metrics Grid**: Custom-styled statistical cards for Total Books (Steel Blue), Available Books (Sea Green), and Issued Books (Firebrick) using subtle linear-gradient overlays.
   - **Custom Donut Pie Chart**: Rather than generic third-party libraries, it uses mathematical graphics (`fillArc` and transparent center rings) to render a modern visual distribution of issued vs available books.
2. **Manage Books Tab**:
   - **Interactive Table View**: Custom `TableCellRenderer` that automatically color-codes active rows (Available rows text in Sea Green, Issued rows text in Firebrick).
   - **Right-Click Context Menu**: Instantly issue, return, or delete books directly from a selected table row.
   - **Double-Click Shortcut**: Double-clicking on any table row automatically triggers a context-sensitive state toggle (issues available books or returns issued books).
3. **Search Catalog Tab**:
   - Provides a text query interface returning instantaneous sub-lists inside a color-matched golden results panel.

---

## 4. Technical Features & UI Design Aesthetics

| Feature | Standard Swing Implementation | Our Implementation |
| :--- | :--- | :--- |
| **Theme / Design** | Gray background, default system window frames, rigid inputs | Rich **glassmorphism**, midnight gradient background, customized rounded components, smooth hover animations |
| **Dashboard Metrics** | Plain Text Labels | Glowing HSL color cards with custom linear-gradient overlays |
| **Statistical Visuals** | None, or basic text lists | Interactive custom-drawn **Donut-style distribution chart** |
| **Data Persistence** | Volatile in-memory only | High-integrity stream-buffered **CSV auto-persistence** |
| **Inventory Interaction**| Standard buttons | Context-aware **right-click menu** + **double-click shortcut bindings** |
| **Row Rendering** | Simple generic lists | Dynamic cell renderers coloring state indicators in real-time |

---

## 5. Security & Input Validation Features
To ensure enterprise-grade stability, the application features strict input and state verification:
- **Duplicate Prevention**: Checks proposed IDs against existing book records before adding, preventing database primary key collisions.
- **Type Safety**: Gracefully intercepts invalid characters or formatting in IDs via Java Exception handling, alerting users with sleek notification messages.
- **State Integrity**: Ensures books cannot be doubly-issued or doubly-returned, preserving state accuracy under rapid clicks.

---

## 6. How to Build & Run

### 6.1 Requirements
* Java Development Kit (JDK 8 or higher)
* Terminal shell (CMD, PowerShell, or Bash)

### 6.2 Standard Compilation (Manual)
From the root directory (`d:\Java_Mini_Project`):
```bash
# Compile all source files into classes inside the src folder
javac -cp src src/library/*.java

# Run the compiled application launcher
java -cp src library.Launcher
```

### 6.3 Automated execution via `run.bat`
An automation shell script `run.bat` is bundled inside the root workspace. Running this file compiles the Java sources, checks for compilation errors, and bootstraps the JVM on success:
```cmd
Double-click 'run.bat' in your file manager, or execute in terminal:
.\run.bat
```

---

## 7. Current Database Snapshot
The backend is powered by `library_data.csv`, housing initial seed records. On startup, the application populates the inventory with these entries:

```csv
101,The Great Gatsby,F. Scott Fitzgerald,true
102,1984,George Orwell,true
103,To Kill a Mockingbird,Harper Lee,true
104,The Catcher in the Rye,J.D. Salinger,true
105,Pride and Prejudice,Jane Austen,true
106,The Hobbit,J.R.R. Tolkien,true
107,Moby Dick,Herman Melville,true
108,War and Peace,Leo Tolstoy,true
109,The Odyssey,Homer,true
110,Crime and Punishment,Fyodor Dostoevsky,true
```

---

## 8. Conclusion & Future Scope
The **Library Management System** demonstrates how traditional desktop GUIs can be transformed into premium-feeling, modern experiences. Through customized UI painting and optimized logic separation, it balances aesthetic visual appeal with reliable, persistent data tracking.

### Recommended Enhancements for Future Releases:
1. **User Authentication Accounts**: Expand the existing database schema to allow library members to register, log in, and request books online.
2. **Due-Date Tracking**: Introduce Calendar/Date pickers to track return dates and compute late fees automatically.
3. **Multi-Format Database**: Migrate from CSV to SQLite or PostgreSQL for transactional resilience and multi-user concurrency.
