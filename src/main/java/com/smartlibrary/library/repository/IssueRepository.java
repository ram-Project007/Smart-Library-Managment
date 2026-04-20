package com.smartlibrary.library.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartlibrary.library.entity.IssueBook;

public interface IssueRepository extends JpaRepository<IssueBook, Long> {

    Optional<IssueBook> findByUserIdAndBookIdAndReturnedFalse(Long userId, Long bookId);

    List<IssueBook> findByUserIdAndFineAmountGreaterThan(Long userId, double amount);
}
