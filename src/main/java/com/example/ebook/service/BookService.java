package com.example.ebook.service;

import com.example.ebook.dto.BookDtos;
import com.example.ebook.model.Book;
import com.example.ebook.model.Page;
import com.example.ebook.model.User;
import com.example.ebook.repo.BookRepository;
import com.example.ebook.repo.PageRepository;
import com.example.ebook.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final PageRepository pageRepository;
    private final UserRepository userRepository;

    public BookService(BookRepository bookRepository, PageRepository pageRepository, UserRepository userRepository) {
        this.bookRepository = bookRepository;
        this.pageRepository = pageRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Book createBook(Long authorId, String title, String description, List<String> pagesContent) {
        User author = userRepository.findById(authorId).orElseThrow();
        Book book = new Book();
        book.setAuthor(author);
        book.setTitle(title);
        book.setDescription(description);
        Book saved = bookRepository.save(book);
        for (int i = 0; i < pagesContent.size(); i++) {
            Page p = new Page();
            p.setBook(saved);
            p.setPageNumber(i + 1);
            p.setContent(pagesContent.get(i));
            pageRepository.save(p);
        }
        return saved;
    }

    @Transactional(readOnly = true)
    public List<BookDtos.BookSummary> listAll() {
        return bookRepository.findAll().stream().map(b -> {
            BookDtos.BookSummary s = new BookDtos.BookSummary();
            s.id = b.getId();
            s.title = b.getTitle();
            s.description = b.getDescription();
            s.authorDisplayName = b.getAuthor().getDisplayName();
            return s;
        }).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<BookDtos.PageResponse> getPages(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        return pageRepository.findByBookOrderByPageNumberAsc(book).stream().map(p -> {
            BookDtos.PageResponse r = new BookDtos.PageResponse();
            r.pageNumber = p.getPageNumber();
            r.content = p.getContent();
            return r;
        }).collect(Collectors.toList());
    }

    @Transactional
    public void deleteBook(Long bookId, Long requesterId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found"));
        if (!book.getAuthor().getId().equals(requesterId)) {
            throw new IllegalArgumentException("Not allowed");
        }
        bookRepository.delete(book);
    }
}
