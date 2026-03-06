package com.books.books_library.book;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Date;

@Entity
@Table(name="books")
public class Book {
    @Id
    @Column(name = "id", unique = true)
    private Integer id;

    @Column(name = "title")
    private String title;

    @Column(name = "authors")
    private String authors;

    @Column(name = "average_rating")
    private Float averageRating;

    @Column(name = "isbn", unique = true)
    private String isbn;

    @Column(name = "isbn_13", unique = true)
    private String isbn13;

    @Column(name = "language_code")
    private String languageCode;

    @Column(name = "num_pages")
    private String numPages;

    @Column(name = "ratings_count")
    private Integer ratingsCount;

    @Column(name = "text_review_count")
    private Integer textReviewCount;

    @Column(name = "publication_date")
    private Date publicationDate;

    @Column(name = "publisher")
    private String publisher;

    public Book() {
    }

    public Book(Integer id, String title, String authors, Float averageRating, String isbn, String isbn13, String languageCode, String numPages, Integer ratingsCount, Integer textReviewCount, Date publicationDate, String publisher) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.averageRating = averageRating;
        this.isbn = isbn;
        this.isbn13 = isbn13;
        this.languageCode = languageCode;
        this.numPages = numPages;
        this.ratingsCount = ratingsCount;
        this.textReviewCount = textReviewCount;
        this.publicationDate = publicationDate;
        this.publisher = publisher;
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthors() {
        return authors;
    }

    public Float getAverageRating() {
        return averageRating;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getIsbn13() {
        return isbn13;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public String getNumPages() {
        return numPages;
    }

    public Integer getRatingsCount() {
        return ratingsCount;
    }

    public Integer getTextReviewCount() {
        return textReviewCount;
    }

    public Date getPublicationDate() {
        return publicationDate;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthors(String authors) {
        this.authors = authors;
    }

    public void setAverageRating(Float averageRating) {
        this.averageRating = averageRating;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setIsbn13(String isbn13) {
        this.isbn13 = isbn13;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public void setNumPages(String numPages) {
        this.numPages = numPages;
    }

    public void setRatingsCount(Integer ratingsCount) {
        this.ratingsCount = ratingsCount;
    }

    public void setTextReviewCount(Integer textReviewCount) {
        this.textReviewCount = textReviewCount;
    }

    public void setPublicationDate(Date publicationDate) {
        this.publicationDate = publicationDate;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
