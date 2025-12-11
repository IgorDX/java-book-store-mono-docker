package com.igor_dx.booknetwork.service;


import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.igor_dx.booknetwork.mapper.BookMapper;
import com.igor_dx.booknetwork.models.Book;
import com.igor_dx.booknetwork.repository.BookRepository;
import com.igor_dx.booknetwork.request.BookRequest;
import com.igor_dx.booknetwork.user.User;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public Long save(BookRequest request, Authentication connectedUser){
        User user = ((User) connectedUser.getPrincipal());
        Book book = bookMapper.toBook(request, user);
            return bookRepository.save(book).getId();
        
    }
}
