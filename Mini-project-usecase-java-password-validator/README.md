# SafeLog Password Checker

This is a basic Java console program that checks whether a password is strong enough based on a few rules. The project is mainly intended to practice core Java concepts like loops, conditions, and handling user input.

## What the Program Does

The application asks the user to enter a password and verifies it using these conditions:

* The password should be **at least 8 characters long**
* It must include **at least one uppercase letter**
* It must contain **at least one number (0–9)**

If any of these conditions are not satisfied, the program doesn’t just reject the password—it tells the user exactly what is missing. The user can keep trying until a valid password is entered.

## Requirements

Before running the program, make sure you have:

* Java (JDK 8 or above) installed
* Access to a terminal or command prompt

## How to Run the Program

1. Open your terminal or command prompt and go to the folder where the file is saved:

   ```bash
   cd path/to/your/project/folder
   ```

2. Compile the Java file:

   ```bash
   javac SafeLogValidator.java
   ```

3. Run the program:

   ```bash
   java SafeLogValidator
   ```

4. Now, enter a password when prompted. The program will check it and give feedback if needed.

## Sample Run

```text
Create password: abc
Password must have at least 8 characters.
Invalid password. Try again.

Create password: mypassword
Include at least one uppercase letter.
Include at least one numeric digit.
Invalid password. Try again.

Create password: MyPass123
Password accepted successfully!
```

## Notes

This is a simple project, but it clearly shows how validation logic can be implemented step by step. You can extend it further by adding checks for special characters or improving the user interface.
