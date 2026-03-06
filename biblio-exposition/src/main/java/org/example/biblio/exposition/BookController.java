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
    private final org.example.biblio.application.LoanService loanService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book ajouter(@RequestBody BookRequest request) {
        return bookService.ajouterLivre(request.getIsbn(), request.getTitre(), request.getAuteur());
    }

    @GetMapping
    public java.util.List<Book> findAll() {
        return bookService.findAll();
    }

    @GetMapping("/search")
    public java.util.List<Book> search(@RequestParam String query) {
        return bookService.search(query);
    }

    @GetMapping("/{id}")
    public Book findById(@PathVariable Long id) {
        return bookService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Livre non trouvé"));
    }

    @GetMapping("/{id}/history")
    public java.util.List<org.example.biblio.domain.Loan> getHistory(@PathVariable Long id) {
        return loanService.getBookHistory(id);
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
