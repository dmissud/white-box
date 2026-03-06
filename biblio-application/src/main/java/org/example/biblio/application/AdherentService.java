package org.example.biblio.application;

import lombok.RequiredArgsConstructor;
import org.example.biblio.domain.Adherent;
import org.example.biblio.infrastructure.AdherentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdherentService {
    private final AdherentRepository adherentRepository;

    @Transactional
    public Adherent inscrire(String nom, String email, int age) {
        Adherent adherent = new Adherent(nom, email, age);
        return adherentRepository.save(adherent);
    }
}
