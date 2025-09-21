package com.example.biblioteca.service;

import com.example.biblioteca.model.Book;
import com.example.biblioteca.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Injeção de dependência do repositório
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    // Método para salvar um livro
    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    // Buscar todos os livros
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Buscar um livro por ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Deletar um livro por ID
    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }
}
