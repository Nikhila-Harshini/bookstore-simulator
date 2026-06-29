package com.bookstore.service;

import com.bookstore.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public BookService() {
        books.add(new Book(idCounter.getAndIncrement(), "The Great Gatsby", "F. Scott Fitzgerald", 12.99, 25));
        books.add(new Book(idCounter.getAndIncrement(), "To Kill a Mockingbird", "Harper Lee", 14.50, 18));
        books.add(new Book(idCounter.getAndIncrement(), "1984", "George Orwell", 11.75, 30));
        books.add(new Book(idCounter.getAndIncrement(), "Pride and Prejudice", "Jane Austen", 10.99, 22));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    public Book addBook(Book book) {
        book.setId(idCounter.getAndIncrement());
        books.add(book);
        return book;
    }

    public boolean purchaseBook(Long id) {
        Optional<Book> optionalBook = getBookById(id);
        if (optionalBook.isEmpty()) {
            return false;
        }
        Book book = optionalBook.get();
        if (book.getStock() <= 0) {
            return false;
        }
        book.setStock(book.getStock() - 1);
        return true;
    }

    public int getTotalInventory() {
        return books.stream().mapToInt(Book::getStock).sum();
    }
}
