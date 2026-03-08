package org.example.biblio.application;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.example.biblio.application.AdherentService;
import org.example.biblio.domain.Adherent;
import org.example.biblio.domain.ports.out.AdherentPort;
import org.junit.jupiter.api.BeforeEach;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdherentServiceTest {

    @Mock
    private AdherentPort adherentPort;

    @InjectMocks
    private AdherentService adherentService;

    @Test
    void shouldCallRepository_WhenInscribingAdult() {
        when(adherentPort.save(any(Adherent.class))).thenAnswer(i -> i.getArguments()[0]);

        adherentService.inscrire("Jean", "jean@email.com", 25, null);

        verify(adherentPort).save(any(Adherent.class));
    }

    @Test
    void shouldCallRepository_WhenInscribingMinorWithValidParent() {
        Adherent parent = new Adherent("Parent", "parent@email.com", 40);
        when(adherentPort.findByEmail("parent@email.com")).thenReturn(java.util.Optional.of(parent));
        when(adherentPort.save(any(Adherent.class))).thenAnswer(i -> i.getArguments()[0]);

        adherentService.inscrire("Enfant", "enfant@email.com", 14, "parent@email.com");

        verify(adherentPort).findByEmail("parent@email.com");
        verify(adherentPort).save(any(Adherent.class));
    }

    @Test
    void shouldThrowException_WhenInscribingMinorWithUnknownParent() {
        when(adherentPort.findByEmail("unknown@email.com")).thenReturn(java.util.Optional.empty());

        org.assertj.core.api.Assertions.assertThatThrownBy(() -> 
            adherentService.inscrire("Enfant", "enfant@email.com", 14, "unknown@email.com")
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessage("Parent introuvable.");
    }
}
