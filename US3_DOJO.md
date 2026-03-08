# US 3 : Contrôle Parental (Approche White Box)

**Préalable** : Assurez-vous d'être sur la bonne branche avant de commencer.
```bash
git checkout solution-US2
git checkout -b dojo-US3
```

## Règle de Gestion Mises à Jour

- **Catégorie de livre** : Les livres ont des catégories (ENFANT, TOUS_PUBLICS, ADULTE).
- **Âge et Parent** : Un adhérent est mineur s'il a moins de 18 ans et doit être rattaché à un adulte.
- ✨ **NOUVEAU** (Contrôle Parental) : Un mineur **ne peut pas** emprunter un livre de catégorie `ADULTE`. Les catégories `ENFANT` et `TOUS_PUBLICS` sont autorisées.

## La Mission de l'Équipe White Box

Votre approche se base sur le "Domain-Driven Design" et l'isolation au niveau de l'orchestrateur (avec `Mockito`).

### 1- Phase RED (Test Driven)
*   **Domaine** : Créez des tests unitaires dans `AdherentTest` (ou un nouveau domaine si vous souhaitez déléguer) pour valider qu'un adhérent donné a le droit, ou non, d'emprunter un type de livre passé en paramètre.
*   **Application** : Dans `LoanServiceTest`, ajoutez un test spécifiant que si on tente d'emprunter un livre adulte pour un mineur (attention, vous n'aurez que les ID en entrée), une exception métier (ex: `IllegalArgumentException`) est levée par la méthode `loanUseCase.emprunter(...)`.

### 2- Phase GREEN (Implémentation)
*   Appliquez le principe **"Tell, Don't Ask"** : c'est l'adhérent qui doit répondre à la question `peutEmprunter(Book livre)` via ses règles métier. (Pas de getters massifs pour faire le calcul en dehors).
*   Faites le lien dans la méthode `emprunter(idAdherent, idBook)` du `LoanService`. Pensez à configurer vos `when(port.findById(...))` lors des appels Mocks pour récupérer le livre et l'adhérent.

### 3- Phase REFACTOR
*   Sécurisez le fait que seul le responsable adulte accède via l'exposition (DataSeeder) ou mettez les annotations Spring adéquates si besoin.
*   Assurez-vous qu'absolument tous les tests en base repassent avec un `mvn clean test`.

---
*💡 Indice : L'ajout de cette simple règle de l'US3 vous vaudra probablement l'adaptation de Mocks et de contexte supplémentaires dans votre LoanService. Constatez la verbosité que cela engendre !*
