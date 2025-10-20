package com.example.ebook.controller;

import com.example.ebook.dto.BookDtos;
import com.example.ebook.model.User;
import com.example.ebook.repo.UserRepository;
import com.example.ebook.service.BookService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;
    private final UserRepository userRepository;

    public BookController(BookService bookService, UserRepository userRepository) {
        this.bookService = bookService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody BookDtos.CreateBookRequest req, HttpSession session) {
        Long uid = (Long) session.getAttribute("uid");
        if (uid == null) {
            return ResponseEntity.status(401).build();
        }
        var u = userRepository.findById(uid).orElseThrow();
        var book = bookService.createBook(u.getId(), req.title, req.description, req.pages);
        return ResponseEntity.ok(book.getId());
    }

    @GetMapping
    public ResponseEntity<List<BookDtos.BookSummary>> list() {
        return ResponseEntity.ok(bookService.listAll());
    }

    @GetMapping("/{id}/pages")
    public ResponseEntity<List<BookDtos.PageResponse>> pages(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getPages(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, HttpSession session) {
        Long uid = (Long) session.getAttribute("uid");
        if (uid == null) {
            return ResponseEntity.status(401).build();
        }
        bookService.deleteBook(id, uid);
        return ResponseEntity.noContent().build();
    }
}
