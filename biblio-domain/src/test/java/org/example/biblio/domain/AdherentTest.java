package org.example.biblio.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class AdherentTest {

    @Test
    void shouldCreateAdherent_WhenDataIsValid() {
        Adherent adherent = new Adherent("Jean Dupont", "jean.dupont@email.com", 25);
        assertThat(adherent.getNom()).isEqualTo("Jean Dupont");
        assertThat(adherent.getEmail()).isEqualTo("jean.dupont@email.com");
        assertThat(adherent.getAge()).isEqualTo(25);
    }

    @Test
    void shouldThrowException_WhenNomIsBlank() {
        assertThatThrownBy(() -> new Adherent("", "jean@email.com", 25))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Le nom est obligatoire.");
    }

    @Test
    void shouldThrowException_WhenEmailIsInvalid() {
        assertThatThrownBy(() -> new Adherent("Jean", "invalid-email", 25))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("L'email est invalide.");
    }

    @Test
    void shouldThrowException_WhenAgeIsUnder18() {
        assertThatThrownBy(() -> new Adherent("Petit Jean", "pj@email.com", 15))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("L'adhérent doit être majeur pour une inscription standard.");
    }
}
