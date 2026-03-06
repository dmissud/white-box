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

## Itération 5 : US-Base-4 - Retour & État
- **PHASE RED** : Extension de `LoanTest` pour vérifier que `retourner()` repasse `disponible` à `true`.
- **PHASE GREEN** : Implémentation de `retourner()` dans l'entité `Loan`.
- **PHASE REFACTOR** : Orchestration dans `LoanService` avec `@Transactional`.

## Itération 6 : Phase Finale & Seeding
- **SEVEN** : Mise en place de `DataSeeder` pour initialiser le système.
- **FINAL** : Revue globale de l'architecture Hexagonale et du Domaine.
- **ÉTAT FINAL** : Système prêt pour l'implémentation des US métier par les participants.





