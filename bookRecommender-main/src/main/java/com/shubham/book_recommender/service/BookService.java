package com.shubham.book_recommender.service;

import com.shubham.book_recommender.entity.Book;
import com.shubham.book_recommender.model.BookDetailResponse;
import com.shubham.book_recommender.exception.BookIdInvalidException;
import com.shubham.book_recommender.exception.BookNotFoundException;
import org.springframework.data.domain.Page;
import java.util.Optional;
import java.util.List; 

public interface BookService {
    Page<Book> getBooks(int page, int size);
    Optional<BookDetailResponse> getBookById(String bookId) throws BookNotFoundException, BookIdInvalidException;
    Book getIfBookExistWithBookId(String bookId) throws BookNotFoundException, BookIdInvalidException;
    Book saveBook(Book book);
    
    List<Book> searchBooks(String query);
}