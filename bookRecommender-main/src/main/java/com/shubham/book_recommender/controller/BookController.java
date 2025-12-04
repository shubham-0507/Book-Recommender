package com.shubham.book_recommender.controller;

import com.shubham.book_recommender.dtos.SearchRequest;
import java.util.List;
import com.shubham.book_recommender.entity.Book;
import com.shubham.book_recommender.exception.BookIdInvalidException;
import com.shubham.book_recommender.exception.BookNotFoundException;
import com.shubham.book_recommender.model.BookDetailResponse;
import com.shubham.book_recommender.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.shubham.book_recommender.service.AiService;

import java.util.Optional;

@RestController
@CrossOrigin("*")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AiService aiService;

    @GetMapping("/books")
    public ResponseEntity<?> getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            Page<Book> books = bookService.getBooks(page, size);
            if (books.hasContent() && !books.getContent().isEmpty())
                return ResponseEntity.ok(books);
            else
                return new ResponseEntity<>("No books found.", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred while fetching the books.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping(value = "/books/{bookId}", produces = "application/json")
    public ResponseEntity<?> getBooksById(@PathVariable("bookId") String bookId) throws BookNotFoundException, BookIdInvalidException {
        try {
            Optional<BookDetailResponse> book = bookService.getBookById(bookId);
            return ResponseEntity.ok(book.get());
        } catch (Exception e) {
            return new ResponseEntity<>("An error occured while fetching the book.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/books")
    public ResponseEntity<?> addBook(@RequestBody Book book) {
        try {
            String textForAi = book.getTitle() + " " + book.getDescription();
            java.util.List<Double> vector = aiService.generateEmbedding(textForAi);
            book.setVector(vector);
            Book savedBook = bookService.saveBook(book);
            return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error adding book: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestBody SearchRequest searchRequest) {
        // 1. Get the query from the request "box"
        String query = searchRequest.getText();
        
        // 2. Ask the service to find matching books (Simulated AI Search)
        List<Book> results = bookService.searchBooks(query);
        
        // 3. Return the results
        return ResponseEntity.ok(results);
    }
}
