package com.igor_dx.booknetwork.repository;

import com.igor_dx.booknetwork.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    
}
