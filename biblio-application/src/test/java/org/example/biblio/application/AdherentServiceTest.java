package org.example.biblio.domain;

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
    void shouldCallRepository_WhenInscribing() {
        when(adherentPort.save(any(Adherent.class))).thenAnswer(i -> i.getArguments()[0]);

        adherentService.inscrire("Jean", "jean@email.com", 25);

        verify(adherentPort).save(any(Adherent.class));
    }
}
