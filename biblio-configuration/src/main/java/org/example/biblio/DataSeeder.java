package org.example.biblio;

import lombok.RequiredArgsConstructor;
import org.example.biblio.application.AdherentService;
import org.example.biblio.application.BookService;
import org.example.biblio.application.LoanService;
import org.example.biblio.domain.Adherent;
import org.example.biblio.domain.Book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AdherentService adherentService;
    private final BookService bookService;
    private final LoanService loanService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Seeding data...");

        // 1. Adherents
        Adherent a1 = adherentService.inscrire("Alice", "alice@example.com", 20);
        Adherent a2 = adherentService.inscrire("Bob", "bob@example.com", 30);

        // 2. Books
        Book b1 = bookService.ajouterLivre("ISBN-1", "Introduction to TDD", "Kent Beck");
        Book b2 = bookService.ajouterLivre("ISBN-2", "Domain Driven Design", "Eric Evans");
        Book b3 = bookService.ajouterLivre("ISBN-3", "Clean Code", "Uncle Bob");

        // 3. Initial Loans
        loanService.emprunter(a1.getId(), b1.getId()); // Emprunt en cours (normal)
        loanService.emprunter(a2.getId(), b2.getId(), LocalDate.now().minusWeeks(3)); // Emprunt EN RETARD (prévu il y a 1 semaine)

        System.out.println("Data seeding completed.");
    }
}
