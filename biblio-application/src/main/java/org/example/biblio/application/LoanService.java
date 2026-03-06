package org.example.biblio.application;

import lombok.RequiredArgsConstructor;
import org.example.biblio.domain.Adherent;
import org.example.biblio.domain.AdherentRepository;
import org.example.biblio.domain.Book;
import org.example.biblio.domain.BookRepository;
import org.example.biblio.domain.Loan;
import org.example.biblio.domain.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {
    private final LoanRepository loanRepository;
    private final AdherentRepository adherentRepository;
    private final BookRepository bookRepository;

    @Transactional
    public Loan emprunter(Long adherentId, Long bookId) {
        Adherent adherent = adherentRepository.findById(adherentId)
                .orElseThrow(() -> new IllegalArgumentException("Adhérent non trouvé."));
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Livre non trouvé."));
        
        Loan loan = new Loan(adherent, book, LocalDate.now());
        return loanRepository.save(loan);
    }

    @Transactional
    public Loan retourner(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Emprunt non trouvé."));
        loan.retourner(LocalDate.now());
        return loanRepository.save(loan);
    }

    public List<Loan> getBookHistory(Long bookId) {
        return loanRepository.findByBookId(bookId);
    }

    public List<Loan> getAdherentHistory(Long adherentId) {
        return loanRepository.findByAdherentId(adherentId);
    }

    public java.util.List<Loan> getOverdueLoans() {
        return loanRepository.findByDateRetourEffectiveIsNullAndDateRetourPrevueBefore(java.time.LocalDate.now());
    }
}
