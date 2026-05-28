package org.example.ss12_bai1.service;



import org.example.ss12_bai1.exception.NotFoundException;
import org.example.ss12_bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();
    private Long currentId = 1L;

    public BookServiceImpl() {
        books.add(new Book(currentId++, "Java Core", "Nguyen Van A", 120000.0));
        books.add(new Book(currentId++, "Spring Boot", "Tran Van B", 150000.0));
    }

    @Override
    public List<Book> getAllBooks() {
        return books;
    }

    @Override
    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Không tìm thấy sách có id = " + id));
    }

    @Override
    public Book createBook(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existingBook = getBookById(id);

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setPrice(book.getPrice());

        return existingBook;
    }

    @Override
    public void deleteBook(Long id) {
        Book book = getBookById(id);
        books.remove(book);
    }
}
