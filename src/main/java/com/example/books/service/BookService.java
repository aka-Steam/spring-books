package com.example.books.service;

import com.example.books.entity.Book;
import com.example.books.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    
    @Autowired
    private BookRepository bookRepository;
    
    // Получить все книги
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    // Получить книгу по ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    // Создать новую книгу
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }
    
    // Обновить существующую книгу
    public Book updateBook(Long id, Book bookDetails) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        
        if (optionalBook.isPresent()) {
            Book book = optionalBook.get();
            book.setTitle(bookDetails.getTitle());
            book.setAuthor(bookDetails.getAuthor());
            book.setYear(bookDetails.getYear());
            book.setDescription(bookDetails.getDescription());
            return bookRepository.save(book);
        } else {
            throw new RuntimeException("Книга с ID " + id + " не найдена");
        }
    }
    
    // Удалить книгу
    public void deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
        } else {
            throw new RuntimeException("Книга с ID " + id + " не найдена");
        }
    }
    
    // Проверить существование книги
    public boolean bookExists(Long id) {
        return bookRepository.existsById(id);
    }
    
    // Дополнительные методы поиска
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }
    
    public List<Book> getBooksByYear(Integer year) {
        return bookRepository.findByYear(year);
    }
    
    public List<Book> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
}
