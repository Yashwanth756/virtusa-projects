# Java Library Management System (Console-Based)

This is a Java console application built to handle basic library tasks. It allows managing books, users, and borrowing activities through a simple menu-driven interface. The main idea behind this project is to understand how different Java concepts work together in a small real-world scenario.

## What the System Covers

Instead of putting everything in one place, the program is divided into sections for better clarity and usage.

### Books Section

* Add books with details such as title and author
* Delete books using their ID
* Update existing book information
* Display the list of all books available

### Users Section

* Add new users with basic details
* View all registered users

### Borrowing & Returns

* Issue books to users for a fixed duration
* Accept returned books
* Check if the return is late and calculate fine if needed
* View the transaction history

### Search Feature

* Find books using keywords (title or author name)

## Requirements

To run this program, you’ll need:

* Java (JDK 8 or higher)
* A terminal or command prompt

## Steps to Execute

1. Open terminal and navigate to your project directory:

   ```bash
   cd path/to/project/src
   ```

2. Compile the source files:

   ```bash
   javac Main.java model/*.java service/*.java storage/*.java
   ```

3. Run the program:

   ```bash
   java Main
   ```

4. After running, a menu will appear. Enter the number of the option you want and proceed accordingly.

## Sample Output

```text id="9x3kq2"
Starting Library System...

========= LIBRARY SYSTEM =========
1. Books Section
2. Users Section
3. Transactions
4. Search
0. Exit
Choose option:
```

## Screenshots

To see how the system behaves during execution, you can look at the `output-images` folder in the project. It contains examples for different operations:

* `books/` → adding, updating, deleting, and viewing books
* `users/` → user registration and listing
* `transaction/` → issuing, returning, and fine calculation
* `search/` → searching books using keywords

## Additional Notes

This project mainly focuses on structuring code using multiple classes and packages. It can be improved further by connecting it to a database, adding a graphical interface, or enhancing the search functionality.
