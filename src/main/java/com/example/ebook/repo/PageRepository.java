package com.example.ebook.repo;

import com.example.ebook.model.Page;
import com.example.ebook.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PageRepository extends JpaRepository<Page, Long> {
    List<Page> findByBookOrderByPageNumberAsc(Book book);
}
