package org.example.biblio.domain;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    java.util.List<Loan> findByBookId(Long bookId);
    java.util.List<Loan> findByAdherentId(Long adherentId);
    java.util.List<Loan> findByDateRetourEffectiveIsNullAndDateRetourPrevueBefore(java.time.LocalDate date);
}
