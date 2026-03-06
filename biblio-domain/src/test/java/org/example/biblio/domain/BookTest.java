package org.example.biblio.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class BookTest {

    @Test
    void shouldCreateBook_WhenDataIsValid() {
        Book book = new Book("978-2070413110", "Le Petit Prince", "Antoine de Saint-Exupéry");
        assertThat(book.getIsbn()).isEqualTo("978-2070413110");
        assertThat(book.getTitre()).isEqualTo("Le Petit Prince");
        assertThat(book.getAuteur()).isEqualTo("Antoine de Saint-Exupéry");
    }

    @Test
    void shouldThrowException_WhenIsbnIsBlank() {
        assertThatThrownBy(() -> new Book("", "Titre", "Auteur"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("L'ISBN est obligatoire.");
    }
}
