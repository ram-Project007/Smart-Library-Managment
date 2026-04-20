package com.smartlibrary.library.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.smartlibrary.library.entity.Book;
import com.smartlibrary.library.repository.BookRepository;
import com.smartlibrary.library.service.Bookservice;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private Bookservice bookService;
    @Autowired
    BookRepository bookRepository;

    @PostMapping("/add")
    public Book addBook(@ModelAttribute Book book,
            @RequestParam("file") MultipartFile file) {

        return bookService.addBook(book, file);
    }

    @GetMapping("/all")
    public List<Book> allBooks() {

        return bookService.getAllBooks();
    }

    @GetMapping
    public Page<Book> getBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

}
