package service;

import model.Book;
import model.Transaction;
import model.User;
import storage.StorageManager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

public class Ls {
    private List<Book> books;
    private List<User> users;
    private List<Transaction> transactions;
    private StorageManager storage;

    private static final double FINE_PER_DAY = 2.0;

    public Ls() {
        this.storage = new StorageManager();
        this.books = storage.loadBooks();
        this.users = storage.loadUsers();
        this.transactions = storage.loadTransactions();
    }

    public void saveAll() {
        storage.saveBooks(books);
        storage.saveUsers(users);
        storage.saveTransactions(transactions);
    }

    public Book addBook(String title, String author) {
        String bookId = "B-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Book book = new Book(bookId, title, author);
        books.add(book);
        saveAll();
        return book;
    }

    public boolean removeBook(String bookId) {
        Optional<Book> bookOpt = books.stream()
                .filter(b -> b.getBookId().equals(bookId))
                .findFirst();

        if (bookOpt.isPresent()) {
            if (bookOpt.get().isIssued()) {
                throw new IllegalStateException("Cannot remove an issued book.");
            }
            books.remove(bookOpt.get());
            saveAll();
            return true;
        }
        return false;
    }

    public boolean updateBook(String bookId, String title, String author) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                if (title != null && !title.trim().isEmpty())
                    book.setTitle(title);
                if (author != null && !author.trim().isEmpty())
                    book.setAuthor(author);
                saveAll();
                return true;
            }
        }
        return false;
    }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q) || b.getAuthor().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public User register(String name, String email) {
        String userId = "U-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        User user = new User(userId, name, email);
        users.add(user);
        saveAll();
        return user;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public Transaction issueBook(String bookId, String userId, int allowedDays) {
        Optional<Book> bookOpt = books.stream().filter(b -> b.getBookId().equals(bookId)).findFirst();
        Optional<User> userOpt = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();

        if (!bookOpt.isPresent() || !userOpt.isPresent()) {
            throw new IllegalArgumentException("Book or User not found.");
        }

        Book book = bookOpt.get();
        if (book.isIssued()) {
            throw new IllegalStateException("Book is already issued.");
        }

        book.setIssued(true);
        String txId = "TX-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Transaction tx = new Transaction(txId, bookId, userId, LocalDate.now(), allowedDays);
        transactions.add(tx);

        saveAll();
        return tx;
    }

    public Transaction returnBook(String bookId) {
        Optional<Transaction> txOpt = transactions.stream()
                .filter(t -> t.getBookId().equals(bookId) && t.getReturnDate() == null)
                .findFirst();

        if (!txOpt.isPresent()) {
            throw new IllegalArgumentException("No active issue found for this book.");
        }

        Transaction tx = txOpt.get();
        tx.setReturnDate(LocalDate.now());
        tx.calculateFine(FINE_PER_DAY);

        books.stream()
                .filter(b -> b.getBookId().equals(bookId))
                .findFirst()
                .ifPresent(b -> b.setIssued(false));

        saveAll();
        return tx;
    }

    public Transaction returnBookSimulatedLate(String bookId, int daysLate) {
        Optional<Transaction> txOpt = transactions.stream()
                .filter(t -> t.getBookId().equals(bookId) && t.getReturnDate() == null)
                .findFirst();

        if (!txOpt.isPresent()) {
            throw new IllegalArgumentException("No active issue found for this book.");
        }

        Transaction tx = txOpt.get();
        LocalDate fakeReturnDate = tx.getDueDate().plusDays(daysLate);
        tx.setReturnDate(fakeReturnDate);
        tx.calculateFine(FINE_PER_DAY);

        books.stream()
                .filter(b -> b.getBookId().equals(bookId))
                .findFirst()
                .ifPresent(b -> b.setIssued(false));

        saveAll();
        return tx;
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
}
