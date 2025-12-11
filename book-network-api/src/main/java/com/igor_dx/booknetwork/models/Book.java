package com.igor_dx.booknetwork.models;

import java.util.List;

import com.igor_dx.booknetwork.user.User;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Book extends BaseEntity {

    private String title;

    @ManyToOne
    private Author author;

    private String isbn;

    private String synopsis;

    private String bookCoverUrl;

    private boolean archived;

    private boolean shareable;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @OneToMany(mappedBy = "book")
    private List<Feedback> feedbacks;

    @OneToMany(mappedBy = "book")
    private List<BookTransactionHistory> histories;
}
