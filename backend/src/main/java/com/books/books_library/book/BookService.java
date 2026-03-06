package com.books.books_library.book;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BookService {
    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<Book> getBooks(){
        return bookRepository.findAll().stream().toList();
    }

    public Optional<Book> getBookById(Integer id){
        return bookRepository.findAll().stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public List<Book> getBooksByAuthorOnPage(String author, Integer page){
        return bookRepository.findAll().stream()
                .filter(book -> book.getAuthors().contains(author))
                .skip(page*100).limit(100)
                .toList();
    }

    public List<Book> getBooksByTitleOnPage(String title, Integer page){
        return bookRepository.findAll().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .skip(page*100).limit(100)
                .toList();
    }

    public List<Book> getBooksAboveRatingOnPage(Float rating, Integer page){
        return bookRepository.findAll().stream()
                .filter(book -> book.getAverageRating() > rating)
                .skip(page*100).limit(100)
                .toList();
    }

    public List<Book> getBooksByPublisherOnPage(String publisher, Integer page){
        return bookRepository.findAll().stream()
                .filter(book -> book.getPublisher().toLowerCase().contains(publisher.toLowerCase()))
                .skip(page*100).limit(100)
                .toList();
    }

    public Book addBook(Book book){
        bookRepository.save(book);
        return book;
    }

    public Optional<Book> updateBook(Book book){
        Optional<Book> existingBook = bookRepository.findBookByTitle(book.getTitle());

        if (existingBook.isEmpty())
            return Optional.empty();

        Book bookToUpdate = existingBook.get();
        bookToUpdate.setAverageRating(book.getAverageRating());
        bookRepository.save(bookToUpdate);

        return Optional.of(book);
    }

    @Transactional
    public void deleteBook(String title){
        bookRepository.deleteBookByTitle(title);
    }
}
