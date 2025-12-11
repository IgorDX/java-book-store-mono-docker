package com.igor_dx.booknetwork.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.igor_dx.booknetwork.models.Book;
import com.igor_dx.booknetwork.request.BookRequest;
import com.igor_dx.booknetwork.user.User;

@Mapper
public interface BookMapper {
    @Mapping(target = "archived", constant = "false")
    @Mapping(target = "owner", source = "user")
    Book toBook(BookRequest request, User user);
}
