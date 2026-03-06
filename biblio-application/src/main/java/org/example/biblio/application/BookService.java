package org.example.biblio.application;

import lombok.RequiredArgsConstructor;
import org.example.biblio.domain.Book;
import org.example.biblio.infrastructure.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    @Transactional
    public Book ajouterLivre(String isbn, String titre, String auteur) {
        if (bookRepository.findByIsbn(isbn).isPresent()) {
            throw new IllegalArgumentException("Un livre avec cet ISBN existe déjà.");
        }
        Book book = new Book(isbn, titre, auteur);
        return bookRepository.save(book);
    }
}
