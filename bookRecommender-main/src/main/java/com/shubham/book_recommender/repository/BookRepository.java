package com.shubham.book_recommender.repository;

import com.shubham.book_recommender.entity.Book;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<Book, String> {
}
