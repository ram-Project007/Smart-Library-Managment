package com.smartlibrary.library.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.smartlibrary.library.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

    Page<Book> findByDeletedFalse(Pageable pageable);

    List<Book> findByTitleContaining(String title);

}
