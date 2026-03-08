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
    void shouldThrowException_WhenMinorHasNoParent() {
        assertThatThrownBy(() -> new Adherent("Petit Jean", "pj@email.com", 15, null))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Un mineur doit être rattaché à un adulte responsable.");
    }

    @Test
    void shouldCreateMinor_WhenParentIsProvided() {
        Adherent parent = new Adherent("Papa Jean", "papa@email.com", 45);
        Adherent minor = new Adherent("Petit Jean", "pj@email.com", 15, parent);
        assertThat(minor.getNom()).isEqualTo("Petit Jean");
    }

    @Test
    void shouldThrowException_WhenParentIsAlsoMinor() {
        Adherent grandParent = new Adherent("Grand", "g@email.com", 45);
        Adherent jeuneParent = new Adherent("Jeune", "jeune@email.com", 17, grandParent);
        assertThatThrownBy(() -> new Adherent("Petit Jean", "pj@email.com", 15, jeuneParent))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("L'adulte responsable doit être majeur.");
    }

    @Test
    void shouldAllowMinorToBorrowNonAdultBook() {
        Adherent parent = new Adherent("Parent", "p@email.com", 40);
        Adherent minor = new Adherent("Enfant", "e@email.com", 12, parent);
        
        Book bookEnfant = new Book("isbn1", "titre", "auteur", org.example.biblio.domain.Categorie.ENFANT);
        Book bookTous = new Book("isbn2", "titre", "auteur", org.example.biblio.domain.Categorie.TOUS_PUBLICS);
        
        assertThat(minor.peutEmprunter(bookEnfant)).isTrue();
        assertThat(minor.peutEmprunter(bookTous)).isTrue();
    }

    @Test
    void shouldDenyMinorToBorrowAdultBook() {
        Adherent parent = new Adherent("Parent", "p@email.com", 40);
        Adherent minor = new Adherent("Enfant", "e@email.com", 12, parent);
        
        Book bookAdulte = new Book("isbn3", "titre", "auteur", org.example.biblio.domain.Categorie.ADULTE);
        
        assertThat(minor.peutEmprunter(bookAdulte)).isFalse();
    }
}
