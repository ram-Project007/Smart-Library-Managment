package com.smartlibrary.library.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartlibrary.library.entity.Book;
import com.smartlibrary.library.entity.IssueBook;
import com.smartlibrary.library.repository.BookRepository;
import com.smartlibrary.library.repository.IssueRepository;

@Service
public class Issueservice {

    @Autowired
    private IssueRepository issueRepo;

    @Autowired
    private BookRepository bookRepo;

    public IssueBook issueBook(Long userId, Long bookId) {

        Book book = bookRepo.findById(bookId).orElse(null);

        if (book.isAvailable()) {

            IssueBook issue = new IssueBook();

            issue.setUserId(userId);
            issue.setBookId(bookId);
            issue.setIssueDate(LocalDate.now());
            issue.setDueDate(LocalDate.now().plusDays(7));

            book.setAvailable(false);
            bookRepo.save(book);

            return issueRepo.save(issue);
        }
        return null;
    }

    public IssueBook returnBook(Long userId, Long bookId) {

        IssueBook issue = issueRepo
                .findByUserIdAndBookIdAndReturnedFalse(userId, bookId)
                .orElseThrow(() -> new RuntimeException("Book not issued"));

        issue.setReturned(true);
        issue.setReturnDate(LocalDate.now());

        // SAFE CHECK
        if (issue.getDueDate() != null) {

            long daysLate = ChronoUnit.DAYS.between(issue.getDueDate(), LocalDate.now());

            if (daysLate > 0) {
                double fine = daysLate * 10; // ₹10 per day
                issue.setFineAmount(fine);
            } else {
                issue.setFineAmount(0);
            }

        } else {
            issue.setFineAmount(0);
        }

        return issueRepo.save(issue);
    }
}
