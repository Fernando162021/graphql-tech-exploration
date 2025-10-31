package com.raccoon.graphql.controller;

import com.raccoon.graphql.model.Author;
import com.raccoon.graphql.model.Book;
import com.raccoon.graphql.repository.AuthorRepository;
import com.raccoon.graphql.repository.BookRepository;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.graphql.data.method.annotation.SubscriptionMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private AuthorRepository authorRepository;

    private static final Sinks.Many<Book> bookSink = Sinks.many().multicast().onBackpressureBuffer();

    @QueryMapping
    public List<Book> books(DataFetchingEnvironment env) {
        boolean authorRequested = env.getSelectionSet().contains("author");
        if (authorRequested) {
            return bookRepository.findAllWithAuthor();
        } else {
            return bookRepository.findAll();
        }
    }

    @QueryMapping
    public Book bookById(@Argument Integer id) {
        return bookRepository.findByIdWithAuthor(id).orElse(null);
    }

    @SchemaMapping
    public Author author(Book book) {
        return book.getAuthor();
    }

    @MutationMapping
    public Book addBook(@Argument String name, @Argument Integer pageCount, @Argument Integer authorId) {
        Author author = authorRepository.findById(authorId).orElse(null);
        if (author == null) return null;
        Book book = Book.builder()
                .name(name)
                .pageCount(pageCount)
                .author(author)
                .build();
        Book savedBook = bookRepository.save(book);
        bookSink.tryEmitNext(savedBook);
        return savedBook;
    }

    @MutationMapping
    public Author addAuthor(@Argument String name) {
        Author author = Author.builder().name(name).build();
        return authorRepository.save(author);
    }

    @SubscriptionMapping
    public Flux<Book> bookAdded() {
        return bookSink.asFlux();
    }
}
