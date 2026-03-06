package com.books.books_library.book;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {
    void deleteBookByTitle(String title);

    Optional<Book> findBookByTitle(String title);

    Optional<Book> findBookById(Integer id);
}
