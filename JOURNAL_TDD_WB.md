# Journal TDD - Biblio White Box

Ce document trace les cycles Red-Green-Refactor pour l'implémentation du projet en mode Boîte Blanche.

## Itération 1 : Socle Technique
- **Action** : Bootstrapping Maven et redirection Swagger UI.
- **Résultat** : Structure multi-module opérationnelle.

## Itération 2 : US-Base-1 - Inscription Adhérents

- **PHASE RED** : Création de `AdherentTest` testant les validations de nom, email et âge (majorité).
- **PHASE GREEN** : Implémenter la logique de validation dans le constructeur de l'entité `Adherent`.
- **PHASE REFACTOR** : Extraction de la logique de validation dans une méthode privée `validate()`.

## Itération 3 : US-Base-2 - Catalogue de Livres

- **PHASE RED** : Tests unitaires sur `Book` (obligations) et `BookService` (unicité ISBN avec Mocks).
- **PHASE GREEN** : Implémentation du contrôle d'unicité dans `BookService`.
- **PHASE REFACTOR** : Validation du modèle riche pour l'entité `Book`.

## Itération 4 : US-Base-3 - Premier Emprunt

- **PHASE RED** : Test unitaire `LoanTest` vérifiant qu'un livre ne peut être emprunté deux fois.
- **PHASE GREEN** : Implémentation de la logique de disponibilité dans le constructeur de `Loan` (modèle riche).
- **PHASE REFACTOR** : Le livre gère lui-même son état de disponibilité.

### Itération 5 : Retour de livre (US 4)

- **PHASE RED** : Création d'un test d'intégration pour le retour de livre.
- **PHASE GREEN** : Implémentation de `retourner()` dans l'entité `Loan`.
- **PHASE REFACTOR** : Orchestration dans `LoanService` avec `@Transactional`.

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
