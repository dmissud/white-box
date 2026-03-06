package org.example.biblio.application;

import org.example.biblio.domain.Book;
import org.example.biblio.domain.Categorie;
import org.example.biblio.domain.ports.out.BookPort;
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
class BookServiceTest {

    @Mock
    private BookPort bookPort;

    @InjectMocks
    private BookService bookService;

    @Test
    void shouldThrowException_WhenIsbnAlreadyExists() {
        String isbn = "978-1234567890";
        when(bookPort.existsByIsbn(isbn)).thenReturn(true);

        assertThatThrownBy(() -> bookService.ajouterLivre(isbn, "New", "Author", Categorie.TOUS_PUBLICS))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("ISBN déjà présent");
    }
}
