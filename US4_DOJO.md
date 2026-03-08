# DOJO TDD - Équipe White Box (Mockist)

## User Story 4 : Responsabilité Solidaire (Retards)

**Règle métier :**
Si un mineur a au moins un emprunt **en retard**, son responsable adulte est **bloqué** : il ne peut plus effectuer de nouvel emprunt pour lui-même jusqu'à ce que le mineur régularise sa situation. (Un emprunt est en retard s'il n'est pas retourné et que la date prévue de retour est dépassée, ou bien pour simplifier, on peut juste interroger qui a des retards).

### Défi Principal de l'US 4

L'entité `Adherent` parent ne possède pas directement la liste de ses enfants (la relation est portée par le mineur : `adulteResponsable`).

1. **Comment trouver les enfants ?** Vous aurez sans doute besoin d'ajouter une méthode dans `AdherentPort` pour trouver les mineurs rattachés à un parent.
2. **Comment trouver les retards ?** Vous aurez besoin d'interroger `LoanPort` pour savoir si un enfant donné a des emprunts en retard (ou s'ils sont Overdue).

### Instructions

1. **Test unitaire (RED)** : Ajoutez un test dans `LoanServiceTest` avec un parent, un enfant, qui vérifie que si le `AdherentPort` renvoie l'enfant, et que le `LoanPort` dit que l'enfant a un retard, alors l'emprunt du parent lève une exception `IllegalArgumentException`.
2. **Implémentation (GREEN)** : Modifiez `LoanService.emprunter` pour que avant d'autoriser l'emprunt, on vérifie si l'adhérent a des enfants (via `AdherentPort.findByAdulteResponsableId(adherentId)`) et pour chaque enfant, on vérifie s'il existe des retards (via une méthode de `LoanPort` telle que `hasOverdueLoans(adherentId)`).
3. **Refactor (REFACTOR)** : Observez la quantité de code Mockito dans ce test d'orchestration. Discutez-en avec l'autre équipe à la fin.

Bonne chance !
