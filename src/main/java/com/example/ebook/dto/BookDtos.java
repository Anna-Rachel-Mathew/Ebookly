package com.example.ebook.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BookDtos {
    public static class CreateBookRequest {
        @NotBlank
        public String title;
        public String description;
        @NotNull
        public List<String> pages; // ordered content per page
    }

    public static class BookSummary {
        public Long id;
        public String title;
        public String description;
        public String authorDisplayName;
    }

    public static class PageResponse {
        public int pageNumber;
        public String content;
    }
}
