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
    private final org.example.biblio.application.LoanService loanService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Adherent inscrire(@RequestBody AdherentRequest request) {
        return adherentService.inscrire(request.getNom(), request.getEmail(), request.getAge());
    }

    @GetMapping
    public java.util.List<Adherent> findAll() {
        return adherentService.findAll();
    }

    @GetMapping("/{id}")
    public Adherent findById(@PathVariable Long id) {
        return adherentService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Adhérent non trouvé"));
    }

    @GetMapping("/{id}/history")
    public java.util.List<org.example.biblio.domain.Loan> getHistory(@PathVariable Long id) {
        return loanService.getAdherentHistory(id);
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
