# Journal TDD - Biblio White Box

Ce document trace les cycles Red-Green-Refactor pour l'implémentation du projet en mode Boîte Blanche.

## Itération 1 : Socle Technique
- **Action** : Bootstrapping Maven et redirection Swagger UI.
- **Résultat** : Structure multi-module opérationnelle.

## Itération 2 : US-Base-1 - Inscription Adhérents
- **PHASE RED** : Création de `AdherentTest` testant les validations de nom, email et âge (majorité).
- **PHASE GREEN** : Implémenter la logique de validation dans le constructeur de l'entité `Adherent`.
- **PHASE REFACTOR** : Extraction de la logique de validation dans une méthode privée `validate()`.

