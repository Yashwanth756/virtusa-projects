import service.Ls;
import model.Book;
import model.User;
import model.Transaction;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static Ls libraryService;
    private static Scanner input;

    public static void main(String[] args) {

        System.out.println("Starting Library System...");
        libraryService = new Ls();
        input = new Scanner(System.in);

        boolean isActive = true;

        while (isActive) {
            displayMainMenu();
            String option = input.nextLine().trim();

            try {
                switch (option) {
                    case "1":
                        handleBooks();
                        break;
                    case "2":
                        handleUsers();
                        break;
                    case "3":
                        handleTransactions();
                        break;
                    case "4":
                        handleSearch();
                        break;
                    case "0":
                        isActive = false;
                        System.out.println("System closed. Goodbye!");
                        break;
                    default:
                        System.out.println("Please enter a valid option.");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        input.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n========= LIBRARY SYSTEM =========");
        System.out.println("1. Books Section");
        System.out.println("2. Users Section");
        System.out.println("3. Transactions");
        System.out.println("4. Search");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    private static void handleBooks() {
        System.out.println("\n--- Books Menu ---");
        System.out.println("1. Add");
        System.out.println("2. Delete");
        System.out.println("3. Modify");
        System.out.println("4. Show All");
        System.out.print("Select: ");

        String choice = input.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Title: ");
                String title = input.nextLine().trim();

                System.out.print("Author: ");
                String author = input.nextLine().trim();

                Book newBook = libraryService.addBook(title, author);
                System.out.println("Added Book ID: " + newBook.getBookId());
                break;

            case "2":
                System.out.print("Book ID: ");
                String removeId = input.nextLine().trim();

                if (libraryService.removeBook(removeId)) {
                    System.out.println("Book removed.");
                } else {
                    System.out.println("Cannot remove book.");
                }
                break;

            case "3":
                System.out.print("Book ID: ");
                String updateId = input.nextLine().trim();

                System.out.print("New Title (optional): ");
                String newTitle = input.nextLine().trim();

                System.out.print("New Author (optional): ");
                String newAuthor = input.nextLine().trim();

                if (libraryService.updateBook(updateId, newTitle, newAuthor)) {
                    System.out.println("Book updated.");
                } else {
                    System.out.println("Update failed.");
                }
                break;

            case "4":
                List<Book> bookList = libraryService.getAllBooks();

                if (bookList.isEmpty()) {
                    System.out.println("Library is empty.");
                } else {
                    for (Book b : bookList) {
                        System.out.println(b);
                    }
                }
                break;

            default:
                System.out.println("Invalid selection.");
        }
    }

    private static void handleUsers() {
        System.out.println("\n--- Users Menu ---");
        System.out.println("1. Add User");
        System.out.println("2. View Users");
        System.out.print("Select: ");

        String choice = input.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Name: ");
                String name = input.nextLine().trim();

                System.out.print("Email: ");
                String email = input.nextLine().trim();

                User user = libraryService.register(name, email);
                System.out.println("User ID: " + user.getUserId());
                break;

            case "2":
                List<User> userList = libraryService.getAllUsers();

                if (userList.isEmpty()) {
                    System.out.println("No users found.");
                } else {
                    userList.forEach(System.out::println);
                }
                break;

            default:
                System.out.println("Invalid selection.");
        }
    }

    private static void handleTransactions() {
        System.out.println("\n--- Transactions ---");
        System.out.println("1. Issue");
        System.out.println("2. Return");
        System.out.println("3. Late Return Simulation");
        System.out.println("4. View Transactions");
        System.out.print("Select: ");

        String choice = input.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.print("Book ID: ");
                String bookId = input.nextLine().trim();

                System.out.print("User ID: ");
                String userId = input.nextLine().trim();

                System.out.print("Days Allowed: ");
                int days = Integer.parseInt(input.nextLine().trim());

                Transaction issueTx = libraryService.issueBook(bookId, userId, days);
                System.out.println("Issued. Tx ID: " + issueTx.getTransactionId());
                break;

            case "2":
                System.out.print("Book ID: ");
                String returnId = input.nextLine().trim();

                Transaction returnTx = libraryService.returnBook(returnId);
                System.out.println("Returned. Fine: $" + returnTx.getFineAmount());
                break;

            case "3":
                System.out.print("Book ID: ");
                String lateId = input.nextLine().trim();

                System.out.print("Days Late: ");
                int lateDays = Integer.parseInt(input.nextLine().trim());

                Transaction lateTx = libraryService.returnBookSimulatedLate(lateId, lateDays);
                System.out.println("Late Return Fine: $" + lateTx.getFineAmount());
                break;

            case "4":
                List<Transaction> transactions = libraryService.getAllTransactions();

                if (transactions.isEmpty()) {
                    System.out.println("No transaction records.");
                } else {
                    transactions.forEach(System.out::println);
                }
                break;

            default:
                System.out.println("Invalid selection.");
        }
    }

    private static void handleSearch() {
        System.out.print("\nSearch keyword: ");
        String keyword = input.nextLine().trim();

        List<Book> results = libraryService.searchBooks(keyword);

        if (results.isEmpty()) {
            System.out.println("No results found for: " + keyword);
        } else {
            System.out.println("Results count: " + results.size());
            results.forEach(System.out::println);
        }
    }
}