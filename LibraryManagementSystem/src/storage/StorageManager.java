package storage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import model.Book;
import model.User;
import model.Transaction;

public class StorageManager {
    private static final String DATA_DIR = "data";
    private static final String BOOKS_FILE = DATA_DIR + File.separator + "books.dat";
    private static final String USERS_FILE = DATA_DIR + File.separator + "users.dat";
    private static final String TRANSACTIONS_FILE = DATA_DIR + File.separator + "transactions.dat";

    public StorageManager() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdir();
        }
    }

    public void saveBooks(List<Book> books) {
        saveData(books, BOOKS_FILE);
    }

    @SuppressWarnings("unchecked")
    public List<Book> loadBooks() {
        return (List<Book>) loadData(BOOKS_FILE);
    }

    public void saveUsers(List<User> users) {
        saveData(users, USERS_FILE);
    }

    @SuppressWarnings("unchecked")
    public List<User> loadUsers() {
        return (List<User>) loadData(USERS_FILE);
    }

    public void saveTransactions(List<Transaction> transactions) {
        saveData(transactions, TRANSACTIONS_FILE);
    }

    @SuppressWarnings("unchecked")
    public List<Transaction> loadTransactions() {
        return (List<Transaction>) loadData(TRANSACTIONS_FILE);
    }

    private void saveData(Object data, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.err.println("Error saving data to " + filePath + ": " + e.getMessage());
        }
    }

    private Object loadData(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data from " + filePath + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
