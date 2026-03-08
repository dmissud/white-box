package org.example.biblio.application;

import org.example.biblio.domain.Adherent;
import org.example.biblio.domain.Book;
import org.example.biblio.domain.Categorie;
import org.example.biblio.domain.ports.out.AdherentPort;
import org.example.biblio.domain.ports.out.BookPort;
import org.example.biblio.domain.ports.out.LoanPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanPort loanPort;
    @Mock
    private AdherentPort adherentPort;
    @Mock
    private BookPort bookPort;

    @InjectMocks
    private LoanService loanService;

    private Adherent parent;
    private Adherent minor;
    private Book adultBook;

    @BeforeEach
    void setUp() {
        parent = new Adherent("Parent", "parent@test.com", 40);
        minor = new Adherent("Minor", "minor@test.com", 15, parent);
        adultBook = new Book("ISBN-123", "Adult Book", "Author", Categorie.ADULTE);
    }

    @Test
    void shouldThrowException_WhenMinorBorrowsAdultBook() {
        // Arrange : configurer les mocks pour renvoyer le mineur et le livre adulte
        when(adherentPort.findById(1L)).thenReturn(Optional.of(minor));
        when(bookPort.findById(2L)).thenReturn(Optional.of(adultBook));

        // Act & Assert
        assertThatThrownBy(() -> loanService.emprunter(1L, 2L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Un mineur ne peut pas emprunter un livre pour adulte.");
    }

    @Test
    void shouldThrowException_WhenAdultBorrowsButChildHasOverdueLoan() {
        // Arrange
        Book bookTousPublics = new Book("ISBN-999", "Livre normal", "Auteur", Categorie.TOUS_PUBLICS);
        
        when(adherentPort.findById(1L)).thenReturn(Optional.of(parent));
        when(bookPort.findById(3L)).thenReturn(Optional.of(bookTousPublics));
        
        // Simuler la récupération des enfants du parent
        when(adherentPort.findByAdulteResponsableId(1L)).thenReturn(java.util.List.of(minor));
        
        // Simuler que cet enfant a un retard
        when(loanPort.hasOverdueLoans(org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(java.time.LocalDate.class))).thenReturn(true);

        // Act & Assert
        assertThatThrownBy(() -> loanService.emprunter(1L, 3L))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Emprunt refusé : un mineur à charge a un emprunt en retard.");
    }
}
