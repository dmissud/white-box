# Journal TDD - Biblio White Box

Ce document trace les cycles Red-Green-Refactor pour l'implémentation du projet en mode Boîte Blanche.

## Itération 1 : Socle Technique
- **Action** : Bootstrapping Maven et redirection Swagger UI.
- **Résultat** : Structure multi-module opérationnelle.

## Itération 2 : US-Base-1 - Inscription Adhérents

- **PHASE RED** : Écriture de `AdherentTest` pour valider les règles du Domaine riche (exception si âge < 18, contraintes sur l'email). Écriture de `AdherentServiceTest` qui utilise **Mockito** pour simuler le `AdherentPort` (`when(adherentPort.existsByEmail(...)).thenReturn(true)`) et vérifier le comportement du Use Case.
- **PHASE GREEN** : Ajout de la logique métier conditionnelle (`if (age < 18) throw new IllegalArgumentException(...)`) dans le constructeur de l'entité `Adherent`. Implémentation du `AdherentService` qui orchestre l'appel au Port OUT.
- **PHASE REFACTOR** : Déplacement des validations d'entité dans des méthodes privées dédiées (`validateAge()`, `validateEmail()`) pour améliorer la lisibilité du constructeur.

## Itération 3 : US-Base-2 - Catalogue de Livres

- **PHASE RED** : Création de `BookTest` (validation ISBN/Titre) et de `BookServiceTest` configurant un mock pour simuler un conflit d'ISBN lors de l'appel à `ajouterLivre()`.
- **PHASE GREEN** : Le `BookService` interroge le `BookPort` et lève une `IllegalArgumentException` si l'ISBN existe déjà, faisant ainsi passer le test au vert.
- **PHASE REFACTOR** : Nettoyage du code d'instanciation dans les tests via des méthodes utilitaires ou l'annotation `@BeforeEach`.

## Itération 4 : US-Base-3 - Premier Emprunt

- **PHASE RED** : Dans `LoanTest`, on tente de créer un emprunt sur un livre où `book.isDisponible() == false`. Le test s'attend à une exception. Dans `LoanServiceTest`, on mocke trois interfaces distinctes (`AdherentPort`, `BookPort`, `LoanPort`) pour tester l'orchestration complète.
- **PHASE GREEN** : La méthode `emprunter()` du livre bascule son état `disponible` à `false`. Le service `LoanService` récupère l'adhérent et le livre via les Ports, puis demande la sauvegarde du nouvel emprunt.
- **PHASE REFACTOR** : Application du principe "Tell, Don't Ask" : c'est l'entité `Loan` (ou `Book`) qui gère les invariants d'état interne, et non le `LoanService`.

### Itération 5 : Retour de livre (US 4)

- **PHASE RED** : Ajout d'une méthode de test dans `LoanServiceTest` avec l'utilisation de `verify(loanPort, times(1)).save(loan)` de Mockito pour s'assurer que l'emprunt mis à jour est bien retourné et sauvegardé.
- **PHASE GREEN** : Implémentation de `loan.retourner(...)` qui renseigne la `dateRetourEffective` et bascule le `Book` lié à nouveau comme disponible.
- **PHASE REFACTOR** : Amélioration de la sémantique métier dans le domaine.

### Itération 6 : Seeding et Validation Globale

- **Test** : Lancement de la suite complète.
- **Réalisation** : Mise en place du `DataSeeder`.
- **Résultat** : Système fonctionnel au démarrage.

### Itération 7 : Endpoints de Consultation (GET)

- **Test** : Vérification de la présence des endpoints GET pour Adhérents, Livres et Emprunts.
- **Réalisation** : Ajout de `findAll`, `findById`, `search` et `history` dans les services et contrôleurs.
- **Résultat** : L'API respecte désormais l'intégralité des spécifications REST.

### Itération 8 : Gestion des Emprunts en Retard
- **Besoin** : Pouvoir tester l'endpoint `/api/loans/overdue` avec des données réelles.
- **Action** : Ajout d'une surcharge `emprunter(..., LocalDate dateEmprunt)` dans `LoanService`.
- **Réalisation** : Mise à jour du `DataSeeder` pour créer un emprunt daté d'il y a 3 semaines.
- **Résultat** : Les tests d'intégration et l'API affichent désormais correctement les retards au démarrage.

## Conclusion

Le système est complet et respecte les principes DDD et l'architecture hexagonale.
