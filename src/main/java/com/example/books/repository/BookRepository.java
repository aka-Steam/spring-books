package com.example.books.repository;

import com.example.books.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    // Поиск книг по автору
    List<Book> findByAuthor(String author);
    
    // Поиск книг по году издания
    List<Book> findByYear(Integer year);
    
    // Поиск книг по названию (содержит подстроку)
    List<Book> findByTitleContainingIgnoreCase(String title);
    
    // Поиск книг по автору и году
    List<Book> findByAuthorAndYear(String author, Integer year);
}
