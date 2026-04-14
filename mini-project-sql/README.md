
---

# Digital Library Audit System

## Overview

This project implements a backend database system designed to monitor and manage library circulation in a community college environment. Instead of focusing only on basic CRUD operations, it emphasizes **audit tracking, overdue penalty detection, usage analysis, and automated cleanup of outdated records**.

Through well-structured SQL queries, the system enables administrators to identify overdue books, evaluate reading patterns, and make smarter decisions about future library acquisitions.

---

## Script File Details (`digital_library_audit.sql`)

All database definitions, sample data, and operational queries are included in a single executable SQL file: **`digital_library_audit.sql`**.

### Key Functionalities

1. **Database Structure Setup (DDL)**

   * **`lib_students`**: Stores student information such as name, email, and enrollment date.
   * **`catalog_books`**: Contains book details including title, author, and category/genre.
   * **`book_loans_log`**: Links students and books, recording borrowing and return activity with proper foreign key constraints.

2. **Sample Data Generation**
   The script inserts realistic test data automatically, including active and inactive users as well as overdue borrow cases. This helps simulate real-world scenarios for testing.

3. **Overdue & Penalty Detection**
   Queries identify books that have not been returned within a 14-day borrowing period. It generates reports highlighting delayed returns and potential penalties.

4. **Usage Analysis (Popularity Tracking)**
   Uses aggregation functions like `COUNT()` and grouping to rank book genres based on how frequently they are borrowed.

5. **Automated Cleanup Process**
   Removes inactive student records (those with no borrowing history for more than three years), ensuring the database remains efficient and up-to-date.

---

## Expected Outputs

After executing the script in tools such as MySQL Workbench or DBeaver, several result sets will be displayed. The `output-images/` folder provides screenshots demonstrating these results.

### 1. Table Creation & Data Setup

**Description:** Confirms successful creation of tables and insertion of sample data without errors.

### 2. Overdue Report

**Description:** Displays students with unreturned books and calculates how long the items have been overdue.

### 3. Genre Popularity Ranking

**Description:** Shows genres sorted by the number of times books were borrowed, proving correct aggregation and joins.

### 4. Inactive Account Removal

**Description:** Demonstrates the deletion of student records that have remained inactive for more than three years.

---

## Steps to Run the Project

1. Open any SQL client (e.g., MySQL Workbench or DBeaver).
2. Load the `digital_library_audit.sql` file.
3. Execute the script completely.
4. Review the generated tables and query outputs to verify audit reports and analytics.

