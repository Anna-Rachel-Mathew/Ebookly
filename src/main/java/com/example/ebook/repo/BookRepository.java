package com.example.ebook.repo;

import com.example.ebook.model.Book;
import com.example.ebook.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthor(User author);
}
