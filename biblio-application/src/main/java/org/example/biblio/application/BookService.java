package org.example.biblio.application;

import lombok.RequiredArgsConstructor;
import org.example.biblio.domain.Book;
import org.example.biblio.domain.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    @Transactional
    public Book ajouterLivre(String isbn, String titre, String auteur) {
        if (bookRepository.existsByIsbn(isbn)) {
            throw new IllegalArgumentException("ISBN déjà présent");
        }
        Book book = new Book(isbn, titre, auteur);
        return bookRepository.save(book);
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public List<Book> search(String query) {
        return bookRepository.findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(query, query);
    }

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }
}
