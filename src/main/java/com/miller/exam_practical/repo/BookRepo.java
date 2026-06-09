package com.miller.exam_practical.repo;

import com.miller.exam_practical.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book, Integer> {
    Book findByAuthorName(String bookName);
}
