package com.books.books_library.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping(path="/api/v1/books")
public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService, BookRepository bookRepository){
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String publisher,
            @RequestParam(required = false) Float rating,
            @RequestParam(required = false) Integer page
    ){
        Stream<Book> allBooks = bookService.getBooks().stream();

        if (title != null){
            allBooks = allBooks.filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()));
        }

        if (author != null){
            allBooks = allBooks.filter(book -> book.getAuthors().toLowerCase().contains(author.toLowerCase()));
        }

        if (publisher != null){
            allBooks = allBooks.filter(book -> book.getPublisher().toLowerCase().contains(publisher.toLowerCase()));
        }

        if (rating != null){
            allBooks = allBooks.filter(book -> book.getAverageRating() > rating);
        }

        if (page == null)
            page = 0;

        return allBooks.skip(page*100).limit(100).toList();
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        Book createdBook = bookService.addBook(book);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Book> updateBook(@RequestBody Book book){
        Optional<Book> createdBook = bookService.updateBook(book);
        return createdBook.map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{bookName}")
    public ResponseEntity<String> deleteBook(@PathVariable String bookName){
        bookService.deleteBook(bookName);
        return new ResponseEntity<>("Book deleted", HttpStatus.OK);
    }

}
