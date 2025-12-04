package com.shubham.book_recommender.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Document(collection = "books")
@Getter
@Setter
public class Book {
    @Id
    private String id;
    private String title;
    private String description;
    private String authors;
    private String img;
    private String previewLink;
    private String publisher;
    private String publishedDate;
    private String infoLink;
    private String categories;
    private Integer ratingsCount;
    private java.util.List<Double> vector;
}
