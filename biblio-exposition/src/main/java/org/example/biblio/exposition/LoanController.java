package org.example.biblio.exposition;

import lombok.RequiredArgsConstructor;
import org.example.biblio.application.LoanService;
import org.example.biblio.domain.Loan;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {
    private final LoanService loanService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Loan emprunter(@RequestBody LoanRequest request) {
        return loanService.emprunter(request.getAdherentId(), request.getBookId());
    }

    @PatchMapping("/{id}/return")
    public Loan retourner(@PathVariable Long id) {
        return loanService.retourner(id);
    }

    @GetMapping("/overdue")
    public java.util.List<Loan> getOverdue() {
        return loanService.getOverdueLoans();
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleIllegalStateException(IllegalStateException e) {
        return e.getMessage();
    }

    @lombok.Data
    public static class LoanRequest {
        private Long adherentId;
        private Long bookId;
    }
}
