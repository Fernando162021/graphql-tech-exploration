package com.raccoon.graphql.repository;

import com.raccoon.graphql.model.Book;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Integer> {
    @EntityGraph(attributePaths = {"author"})
    @Query("select b from Book b")
    List<Book> findAllWithAuthor();

    @EntityGraph(attributePaths = {"author"})
    @Query("select b from Book b where b.id = :id")
    Optional<Book> findByIdWithAuthor(@Param("id") Integer id);
}
