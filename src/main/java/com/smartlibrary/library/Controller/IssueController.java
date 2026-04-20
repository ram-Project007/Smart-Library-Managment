package com.smartlibrary.library.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartlibrary.library.entity.IssueBook;
import com.smartlibrary.library.repository.IssueRepository;
import com.smartlibrary.library.service.Issueservice;

@RestController
@RequestMapping("/book")
public class IssueController {

    @Autowired
    private Issueservice issueService;
    @Autowired
    private IssueRepository issueRepo;

    @GetMapping("/fine/{userId}")
    public List<IssueBook> getUserFines(@PathVariable Long userId) {
        return issueRepo.findByUserIdAndFineAmountGreaterThan(userId, 0);
    }

    @PostMapping("/issue")
    public IssueBook issueBook(
            @RequestParam Long userId,
            @RequestParam Long bookId) {

        return issueService.issueBook(userId, bookId);
    }

    @PostMapping("/return")
    public IssueBook returnBook(
            @RequestParam Long userId,
            @RequestParam Long bookId) {

        return issueService.returnBook(userId, bookId);
    }

}
