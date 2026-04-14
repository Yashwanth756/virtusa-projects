
CREATE TABLE IF NOT EXISTS lib_students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email_address VARCHAR(150),
    enrollment_date DATE,
    account_status VARCHAR(20) DEFAULT 'ACTIVE'
);

-- Table to store books catalog
CREATE TABLE IF NOT EXISTS catalog_books (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    book_title VARCHAR(255) NOT NULL,
    author_name VARCHAR(150),
    book_category VARCHAR(100),
    published_year INT
);

-- Table to track book issuance and returns
CREATE TABLE IF NOT EXISTS book_loans_log (
    loan_id INT PRIMARY KEY AUTO_INCREMENT,
    item_id INT,
    student_id INT,
    issue_date DATE NOT NULL,
    return_date DATE,
    FOREIGN KEY (item_id) REFERENCES catalog_books(item_id),
    FOREIGN KEY (student_id) REFERENCES lib_students(student_id)
);

-- ------------------------------------------------------------------------------
-- Sample Data Population
-- ------------------------------------------------------------------------------

INSERT INTO lib_students (first_name, last_name, email_address, enrollment_date) VALUES
('Amelia', 'Pond', 'apond.tardis@univ.edu', '2020-08-25'),
('Desmond', 'Hume', 'dhume.hatch@univ.edu', '2019-09-12'),
('Walter', 'Bishop', 'wbishop.fringe@univ.edu', '2023-01-10'),
('Ariadne', 'Cobb', 'acobb.dreams@univ.edu', '2021-11-05'),
('Geralt', 'Rivia', 'grivia.kaer@univ.edu', '2018-05-20'); -- Older inactive student

INSERT INTO catalog_books (book_title, author_name, book_category, published_year) VALUES
('The Quantum Paradox', 'Elias Thorne', 'Science Fiction', 2015),
('Echoes of the Ancient Kingdom', 'Lyra Vance', 'History', 2008),
('Algorithmic Symphony', 'Dr. Aris Thorne', 'Technology', 2022),
('Shadows of the Forgotten', 'Elara Quin', 'Fantasy', 2019),
('Principles of Advanced Mechanics', 'Silas Newton', 'Science', 2001);

INSERT INTO book_loans_log (item_id, student_id, issue_date, return_date) VALUES
(1, 1, DATE_SUB(CURRENT_DATE, INTERVAL 20 DAY), NULL), -- Overdue item (20 days)
(2, 3, DATE_SUB(CURRENT_DATE, INTERVAL 10 DAY), NULL), -- Not overdue yet (10 days)
(4, 2, DATE_SUB(CURRENT_DATE, INTERVAL 5 DAY), DATE_SUB(CURRENT_DATE, INTERVAL 1 DAY)), -- Returned
(3, 4, DATE_SUB(CURRENT_DATE, INTERVAL 45 DAY), NULL), -- Overdue item (45 days)
(2, 2, DATE_SUB(CURRENT_DATE, INTERVAL 30 DAY), DATE_SUB(CURRENT_DATE, INTERVAL 10 DAY)), -- Returned history
(1, 4, DATE_SUB(CURRENT_DATE, INTERVAL 4 YEAR), DATE_SUB(CURRENT_DATE, INTERVAL 365 * 3 + 350 DAY)); -- Old record


-- 2. Overdue Logic (Penalty Report)


SELECT 
    s.student_id,
    CONCAT(s.first_name, ' ', s.last_name) AS student_name,
    b.book_title,
    l.issue_date,
    DATEDIFF(CURRENT_DATE, l.issue_date) AS total_days_held
FROM 
    lib_students s
JOIN 
    book_loans_log l ON s.student_id = l.student_id
JOIN 
    catalog_books b ON l.item_id = b.item_id
WHERE 
    l.return_date IS NULL 
    AND DATEDIFF(CURRENT_DATE, l.issue_date) > 14;

-- 3. Popularity Index

SELECT 
    b.book_category,
    COUNT(l.loan_id) AS total_borrow_count
FROM 
    catalog_books b
JOIN 
    book_loans_log l ON b.item_id = l.item_id
GROUP BY 
    b.book_category
ORDER BY 
    total_borrow_count DESC;


-- 4. Data Cleanup

DELETE FROM lib_students
WHERE student_id NOT IN (
    SELECT DISTINCT student_id 
    FROM book_loans_log
    WHERE issue_date >= DATE_SUB(CURRENT_DATE, INTERVAL 3 YEAR)
)
AND enrollment_date < DATE_SUB(CURRENT_DATE, INTERVAL 3 YEAR);

