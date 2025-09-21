package com.example.biblioteca.repository;

import com.example.biblioteca.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//Extende JpaRepository para ter métodos prontos como save, findAll, findById, deleteById, etc.
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
