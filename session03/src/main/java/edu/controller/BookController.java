package edu.controller;

import edu.model.dto.response.ApiDataResponse;
import edu.model.entity.Book;
import edu.service.BookService;
import edu.service.impl.BookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Book>>> getBooks() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list books successfully!",
                bookService.getAllBooks(),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Book>> addBook(@RequestBody Book book) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Added book successfully!",
                bookService.createBook(book, book.getAuthor().getId()),
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @GetMapping("/by-author")
    public ResponseEntity<ApiDataResponse<List<Book>>> getBooksByAuthor(@RequestParam Long authorId) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get books by author "+authorId+" successfully!",
                bookService.getBooksByAuthor(authorId),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<ApiDataResponse<List<Book>>> getBooksByTitleOrAuthor(@RequestParam String title,@RequestParam String authorName) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get books by title "+title+" or author name "+authorName+" successfully!",
                bookService.findBooksByTitleAndAuthorName(title,authorName),
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
