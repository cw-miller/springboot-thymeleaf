package com.miller.exam_practical.controller;

import com.miller.exam_practical.dto.BookDTO;
import com.miller.exam_practical.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "book-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new BookDTO());
        return "book-form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        BookDTO existingBook = bookService.getBookById(id);
        model.addAttribute("book", existingBook);

        return "book-form";
    }

    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") BookDTO bookDTO) {
        if (bookDTO.getId() > 0) {
            bookService.updateBook(bookDTO.getId(), bookDTO);
        } else {
            bookService.createBook(bookDTO);
        }

        return "redirect:/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") int id) {
        bookService.deleteBook(id);

        return "redirect:/books";
    }
}