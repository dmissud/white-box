# US 2 - Inscription des Mineurs (Dojo - White Box)

## Contexte
L'US 2 introduit la gestion des familles. Voici les nouvelles règles :
- Un adhérent est **Mineur** s'il a moins de 18 ans.
- Un mineur **DOIT** être rattaché à un adhérent Adulte (le responsable légal). Sans cela, son inscription est refusée.
- Un adulte peut bien entendu être responsable de plusieurs mineurs.

## Objectif de l'exercice (TDD Strict)
Vous allez implémenter la logique métier de l'US 2 dans une approche **Boîte Blanche (White Box)**. En White Box, on va mettre l'accent sur le comportement du Domaine et isoler le service via des Mocks.

> **⚠️ Prérequis Git : Partez sur une base saine !**
> Avant de commencer à coder, assurez-vous de créer votre branche de travail à partir de la solution de l'US 1 :
> ```bash
> git checkout solution-US1
> git checkout -b dojo-US2
> ```

1. **🔴 RED** : Écrire un test dans `AdherentTest` pour affirmer qu'un mineur (âge < 18) sans parent lève une exception (ou est invalide). Le test doit échouer.
2. **🟢 GREEN** : Modifier l'entité `Adherent` en lui ajoutant un parent et adapter la règle de validation de la majorité (méthode `validate(...)`).
3. **🔵 REFACTOR** : Adaptez `AdherentServiceTest`. Le service d'inscription va devoir recevoir en paramètre l'identifiant (ID ou email) du parent responsable pour pouvoir vérifier l'âge de la personne à lier. Vous allez devoir *Mocker* le repository pour simuler la recherche du parent.

---

## Étude d'impact sur la Boîte Blanche (White Box)

En *Boîte Blanche*, vos Use Cases (`AdherentServiceTest` par exemple) doivent tester toutes les permutations possibles. Pour valider l'inscription d'un mineur, le service doit d'abord vérifier que l'adulte responsable existe bien.

**Impact attendu : Le Poids des Dépendances**  
Pour simuler (Mocker) la recherche du parent, vous allez devoir configurer votre faux `AdherentRepository` avec Mockito. Vous ressentirez sûrement le besoin de créer des méthodes d'Arrange lourdes (ex: `when(repository.findByEmail("adulte@mail.com")).thenReturn(Optional.of(adulteModele));`) avant même de pouvoir tester la simple souscription d'un mineur dans le service. L'effort de Setup dans les mocks illustre la difficulté du couplage avec les dépendances externes.

<details>
<summary>💡 En cas de blocage (Solution détaillée pour White Box)</summary>

**📋 Instructions pour implémenter l'US 2 :**

1. **Modification du Domaine (`Adherent.java`)** : 
   - Ajoutez le champ `private Adherent adulteResponsable;`.
   - Vous pouvez surcharger le constructeur existant ou en créer un nouveau : `public Adherent(String nom, String email, int age, Adherent adulteResponsable)`.
   - Mettez à jour la méthode `validate(...)`. Si l'âge est < 18, `adulteResponsable` ne doit pas être null. S'il est fourni, il faut également vérifier que cet `adulteResponsable` a bien >= 18 ans (récursivité métier).
2. **Adapter les tests du Domaine (`AdherentTest.java`)** : 
   - Modifiez ou ajoutez des cas de test pour valider ces nouvelles règles métier au coeur de l'entité. Les tests instanciant de simples adultes par défaut devront potentiellement compiler avec un constructeur à `null` pour le parent, ou le constructeur historique.
3. **Mise à jour des Ports (Le Contrat)** : 
   - Modifiez `AdherentUseCase.java` : Ajoutez par exemple `String emailParent` à la signature de la méthode `inscrire(...)`.
4. **Implémentation du Service (`AdherentService.java`)** :
   - Au début de la méthode `inscrire`, vérifiez si `emailParent` est fourni.
   - Si oui, effectuez un `adherentRepository.findByEmail(emailParent)`.
   - S'il n'existe pas, instanciez l'entité de toute façon : c'est l'entité `Adherent` qui va rejeter l'instanciation si son âge < 18 et que le paramètre `adulteResponsable` est vide ou introuvable.
5. **Modification des Tests de Service (`AdherentServiceTest.java`)** :
   - Le mur rouge ! Vos anciens appels à `adherentService.inscrire("Alice", ...)` ne compilent plus. Ajoutez `null` pour les inscriptions d'adultes "simples".
   - Pour tester l'inscription d'un mineur, créez au préalable un `Adherent adulte` (sans le sauvegarder), puis instruisez Mockito : `when(adherentRepository.findByEmail("adulte@mail")).thenReturn(Optional.of(adulte));`.
6. **Mise à jour du RestController (`AdherentController.java`)** :
   - Adapter le DTO de la requête pour lire le champ optionnel correspondant au parent, et le relayer au Use Case.
</details>

---
> **Prêts pour le Dojo ?** Exécutez le cycle RED-GREEN-REFACTOR !
