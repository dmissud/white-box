# Document Projet : Architecture et Modélisation (White Box)

Ce document fournit l'analyse de l'architecture du système de gestion de bibliothèque, implémenté selon les principes de l'**Architecture Hexagonale** (Ports & Adapters) et du **Domain-Driven Design (DDD)**. Les choix d'implémentation sont partagés entre les deux projets, la différence résidant dans la stratégie de tests (ici, TDD classique ciblant les classes et couches).

## 1. Modèle du Domaine (Aspect Statique)

Le modèle riche centralise les règles métier au sein des entités. Il est interdit d'introduire des états invalides dans le système : l'âge de l'adhérent est vérifié, l'unicité de l'email et de l'ISBN est respectée, et on s'assure qu'un livre ne peut être emprunté s'il l'est déjà.

```mermaid
classDiagram
    %% Entités du Domaine
    class Adherent {
        -Long id
        -String nom
        -String email
        -int age
        +Adherent(nom, email, age)
        -validate()
    }
    
    class Book {
        -Long id
        -String isbn
        -String titre
        -String auteur
        -boolean disponible
        +Book(isbn, titre, auteur)
        -validate()
        +emprunter()
        +retourner()
    }
    
    class Loan {
        -Long id
        -Adherent adherent
        -Book book
        -LocalDate dateEmprunt
        -LocalDate dateRetourPrevue
        -LocalDate dateRetourEffective
        +Loan(adherent, book, dateEmprunt)
        +retourner(dateRetour)
    }
    
    %% Interfaces (Ports Sortants)
    class AdherentRepository {
        <<interface>>
        +findById(id) Optional~Adherent~
        +findByEmail(email) Optional~Adherent~
        +findAll() List~Adherent~
    }
    
    class BookRepository {
        <<interface>>
        +findById(id) Optional~Book~
        +findByIsbn(isbn) Optional~Book~
        +findAll() List~Book~
        +findByTitreContainingOrAuteurContaining(t, a) List~Book~
    }
    
    class LoanRepository {
        <<interface>>
        +save(loan) Loan
        +findById(id) Optional~Loan~
        +findByBookId(bookId) List~Loan~
        +findByAdherentId(adherentId) List~Loan~
        +findByDateRetourEffectiveIsNullAndDateRetourPrevueBefore(date) List~Loan~
    }

    %% Relations
    Loan "*" --> "1" Adherent : emprunteur
    Loan "*" --> "1" Book : livre
    AdherentRepository ..> Adherent : gère
    BookRepository ..> Book : gère
    LoanRepository ..> Loan : gère
```

## 2. Cas d'Usage (Diagrammes de Séquence)

### 2.1. Cas d'Usage : Inscrire un Adhérent

Ce diagramme montre comment le système valide les règles métier (pas de doublon d'email, majorité requise) lors de la création d'un adhérent.

```mermaid
sequenceDiagram
    actor Client
    participant Controller as AdherentController
    participant Service as AdherentService
    participant Repo as AdherentRepository
    participant Entity as Adherent
    
    Client->>Controller: POST /api/adherents (nom, email, age)
    Controller->>Service: inscrire(nom, email, age)
    Service->>Repo: findByEmail(email)
    Repo-->>Service: Optional.empty
    Service->>Entity: new Adherent(nom, email, age)
    Note over Entity: Validation DDD (âge >= 18, format email)
    Service->>Repo: save(adherent)
    Repo-->>Service: Adherent (avec ID)
    Service-->>Controller: Adherent
    Controller-->>Client: 200 OK (JSON Adherent)
```

### 2.2. Cas d'Usage : Emprunter un Livre

Le système garantit par la conception riche des entités qu'un livre non disponible ne peut générer de nouvel emprunt.

```mermaid
sequenceDiagram
    actor Client
    participant Controller as LoanController
    participant Service as LoanService
    participant AdherentRepo as AdherentRepository
    participant BookRepo as BookRepository
    participant Entity as Loan
    participant LoanRepo as LoanRepository
    
    Client->>Controller: POST /api/loans (adherentId, bookId)
    Controller->>Service: emprunter(adherentId, bookId)
    Service->>AdherentRepo: findById(adherentId)
    AdherentRepo-->>Service: Adherent
    Service->>BookRepo: findById(bookId)
    BookRepo-->>Service: Book
    Service->>Entity: new Loan(Adherent, Book, dateEmprunt)
    
    Note over Entity: L'entité Loan interroge Book
    Entity->>Book: isDisponible()
    alt Indisponible
        Entity--xService: Throws IllegalStateException
    else Disponible
        Entity->>Book: book.emprunter() (disponible = false)
        Service->>LoanRepo: save(loan)
        LoanRepo-->>Service: Loan (avec ID généré)
        Service-->>Controller: Loan
        Controller-->>Client: 200 OK (JSON Loan)
    end
```

### 2.3. Cas d'Usage : Consulter les Emprunts en Retard

Recherche des données exposées via un endpoint de reporting.

```mermaid
sequenceDiagram
    actor Client
    participant Controller as LoanController
    participant Service as LoanService
    participant LoanRepo as LoanRepository
    
    Client->>Controller: GET /api/loans/overdue
    Controller->>Service: getOverdueLoans()
    Service->>LoanRepo: findByDateRetourEffectiveIsNullAndDateRetourPrevueBefore(now)
    Note right of LoanRepo: Filtre DB: non retourné && date prév < mnt
    LoanRepo-->>Service: List<Loan>
    Service-->>Controller: List<Loan>
    Controller-->>Client: 200 OK (JSON Liste de prêts)
```

## 3. Stratégie de Tests Existants (White Box)

La stratégie de test pour la "Boîte Blanche" se concentre sur une isolation forte de chaque composant pour faciliter le ciblage des erreurs :

*   **Tests Unitaires du Domaine :** Les entités (ex: `Adherent`, `Book`, `Loan`) sont testées de manière totalement isolée de tout framework pour valider les pures règles métier (validation d'âge minimum, contraintes de format, vérification de la disponibilité d'un livre).
*   **Tests Unitaires de l'Application (Use Cases) :** Les services applicatifs (ex: `AdherentService`, `BookService`) sont testés en isolation. Pour ce faire, nous utilisons le framework **Mockito** afin de créer des "Bouchons intelligents" (Mocks) des Ports Sortants (`AdherentPort`, `BookPort`).
    *   *Exemple :* Dans `BookServiceTest`, on vérifie le comportement conditionnel du service (lever une exception si l'ISBN existe déjà). On dicte au mock son comportement (`when(bookPort.existsByIsbn(...)).thenReturn(true)`) et on vérifie si des méthodes précises ont bien été appelées (`verify(bookPort, times(1)).save(...)`).
*   **Bilan de l'approche :**
    *   **Avantages :** Permet de localiser extrêmement vite un bug (si un test unitaire échoue, le problème se situe exactement dans la classe testée). Les tests s'exécutent très rapidement.
    *   **Inconvénients :** Induit un couplage fort entre le test et l'implémentation interne (Test structurel). Lors d'une modification profonde du comportement interne d'une classe (même si le résultat fonctionnel reste le même), il est fréquent de devoir réécrire (ou adapter) les mocks (bouchons) dans les tests associés.
