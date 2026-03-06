package org.example.biblio.exposition;

import lombok.RequiredArgsConstructor;
import org.example.biblio.application.AdherentService;
import org.example.biblio.domain.Adherent;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/adherents")
@RequiredArgsConstructor
public class AdherentController {
    private final AdherentService adherentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Adherent inscrire(@RequestBody AdherentRequest request) {
        return adherentService.inscrire(request.getNom(), request.getEmail(), request.getAge());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleIllegalArgumentException(IllegalArgumentException e) {
        return e.getMessage();
    }

    @lombok.Data
    public static class AdherentRequest {
        private String nom;
        private String email;
        private int age;
    }
}
