package com.smartlibrary.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.smartlibrary.library.entity.Book;
import com.smartlibrary.library.repository.BookRepository;

@Service
public class Bookservice {

    private static final String UPLOAD_DIR = "uploads/";

    @Autowired
    private BookRepository bookRepo;

    public Book addBook(Book book, MultipartFile file) {

        // Save file (example)
        String fileName = file.getOriginalFilename();
        book.setImagePath(fileName);

        book.setAvailable(true);
        return bookRepo.save(book);
    }

    public List<Book> getAllBooks() {

        return bookRepo.findAll();
    }

    public Page<Book> getBooks(Pageable pageable) {
        return bookRepo.findByDeletedFalse(pageable);
    }

}
