package library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles core business logic and file operations for the Library.
 */
public class Library {
    private ArrayList<Book> books;
    private final String dataFilePath = "library_data.csv";

    public Library() {
        this.books = new ArrayList<>();
        loadData();
    }

    public void addBook(Book book) {
        books.add(book);
        saveData();
    }

    public boolean deleteBook(int bookId) {
        boolean removed = books.removeIf(b -> b.getBookId() == bookId);
        if (removed) {
            saveData();
        }
        return removed;
    }

    public boolean issueBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                if (book.isAvailable()) {
                    book.setAvailable(false);
                    saveData();
                    return true;
                } else {
                    return false; // Already issued
                }
            }
        }
        return false; // Not found
    }

    public boolean returnBook(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    saveData();
                    return true;
                } else {
                    return false; // Already available
                }
            }
        }
        return false; // Not found
    }

    public List<Book> searchBook(String query) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (String.valueOf(book.getBookId()).equals(query) || 
                book.getTitle().toLowerCase().contains(query.toLowerCase())) {
                results.add(book);
            }
        }
        return results;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public int getTotalBooks() {
        return books.size();
    }

    public int getAvailableBooks() {
        int count = 0;
        for (Book b : books) {
            if (b.isAvailable()) count++;
        }
        return count;
    }

    public int getIssuedBooks() {
        return getTotalBooks() - getAvailableBooks();
    }

    /**
     * Loads book data from a CSV file.
     */
    private void loadData() {
        File file = new File(dataFilePath);
        if (!file.exists()) {
            return; // No data to load
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == 4) {
                    try {
                        int id = Integer.parseInt(values[0]);
                        String title = values[1];
                        String author = values[2];
                        boolean isAvailable = Boolean.parseBoolean(values[3]);
                        books.add(new Book(id, title, author, isAvailable));
                    } catch (NumberFormatException e) {
                        System.err.println("Skipping invalid record: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading data file: " + e.getMessage());
        }
    }

    /**
     * Saves book data to a CSV file.
     */
    private void saveData() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(dataFilePath))) {
            for (Book book : books) {
                bw.write(book.getBookId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.isAvailable());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving data file: " + e.getMessage());
        }
    }
}
