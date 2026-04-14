package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private String transactionId;
    private String bookId;
    private String userId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;

    public Transaction(String transactionId, String bookId, String userId, LocalDate issueDate, int allowedDays) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.userId = userId;
        this.issueDate = issueDate;
        this.dueDate = issueDate.plusDays(allowedDays);
        this.returnDate = null;
        this.fineAmount = 0.0;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getBookId() {
        return bookId;
    }

    public String getUserId() {
        return userId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }

    public void calculateFine(double finePerDay) {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            this.fineAmount = daysLate * finePerDay;
        } else {
            this.fineAmount = 0.0;
        }
    }

    @Override
    public String toString() {
        String base = String.format("Transaction[ID=%s, BookID=%s, UserID=%s, IssueDate=%s, DueDate=%s]",
                transactionId, bookId, userId, issueDate, dueDate);
        if (returnDate != null) {
            base += String.format(" [Returned on %s, Fine: %.2f]", returnDate, fineAmount);
        } else {
            base += " [Status: Not yet returned]";
        }
        return base;
    }
}
