package org.example.biblio.exposition;

import lombok.RequiredArgsConstructor;
import org.example.biblio.application.BookService;
import org.example.biblio.domain.Book;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book ajouter(@RequestBody BookRequest request) {
        return bookService.ajouterLivre(request.getIsbn(), request.getTitre(), request.getAuteur());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgumentException(IllegalArgumentException e) {
        return e.getMessage();
    }

    @lombok.Data
    public static class BookRequest {
        private String isbn;
        private String titre;
        private String auteur;
    }
}
