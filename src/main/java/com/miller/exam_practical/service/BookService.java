package com.miller.exam_practical.service;

import com.miller.exam_practical.dto.BookDTO;
import com.miller.exam_practical.model.Book;
import com.miller.exam_practical.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    BookRepo bookRepo;

    public BookDTO createBook(BookDTO dto) {
        Book book = toEntity(dto);
        Book savedBook = bookRepo.save(book);
        return toDTO(savedBook);
    }

    public List<BookDTO> getAllBooks() {
        return bookRepo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public BookDTO getBookById(int id) {
        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        return toDTO(book);
    }

    public void deleteBook(int id) {
        if (!bookRepo.existsById(id)) {
            throw new RuntimeException("Book not found with id: " + id);
        }
        bookRepo.deleteById(id);
    }

    public BookDTO updateBook(int id, BookDTO dto) {
        Book existingBook = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        existingBook.setBookName(dto.getBookName());
        existingBook.setAuthorName(dto.getAuthorName());

        Book updatedBook = bookRepo.save(existingBook);
        return toDTO(updatedBook);
    }

    Book toEntity(BookDTO dto) {
        Book book = new Book();
        book.setId(dto.getId());
        book.setBookName(dto.getBookName());
        book.setAuthorName(dto.getAuthorName());

        return book;
    }

    BookDTO toDTO(Book book) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setBookName(book.getBookName());
        dto.setAuthorName(book.getAuthorName());

        return dto;
    }
}
