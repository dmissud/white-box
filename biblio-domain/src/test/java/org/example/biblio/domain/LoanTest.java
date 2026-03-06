package org.example.biblio.domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

class LoanTest {

    @Test
    void shouldCreateLoan_WhenBookIsAvailable() {
        Adherent adherent = new Adherent("Jean", "jean@email.com", 25);
        Book book = new Book("123", "Title", "Author", Categorie.TOUS_PUBLICS);
        
        Loan loan = new Loan(adherent, book, LocalDate.now());
        
        assertThat(loan.getAdherent()).isEqualTo(adherent);
        assertThat(loan.getBook()).isEqualTo(book);
        assertThat(book.isDisponible()).isFalse();
    }

    @Test
    void shouldThrowException_WhenBookIsUnavailable() {
        Adherent adherent1 = new Adherent("Jean", "jean@email.com", 25);
        Adherent adherent2 = new Adherent("Paul", "paul@email.com", 30);
        Book book = new Book("123", "Title", "Author", Categorie.TOUS_PUBLICS);
        
        new Loan(adherent1, book, LocalDate.now()); // First loan
        
        assertThatThrownBy(() -> new Loan(adherent2, book, LocalDate.now()))
            .isInstanceOf(IllegalStateException.class)
            .hasMessage("Le livre est déjà emprunté.");
    }

    @Test
    void shouldMakeBookAvailable_WhenReturned() {
        Adherent adherent = new Adherent("Jean", "jean@email.com", 25);
        Book book = new Book("123", "Title", "Author", Categorie.TOUS_PUBLICS);
        Loan loan = new Loan(adherent, book, LocalDate.now());
        
        loan.retourner(LocalDate.now());
        
        assertThat(book.isDisponible()).isTrue();
        assertThat(loan.getDateRetourEffective()).isNotNull();
    }
}
