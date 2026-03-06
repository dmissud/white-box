# US 1 - Catégorisation des Livres (Dojo - White Box)

## Contexte
Notre gestionnaire de bibliothèque doit évoluer. Il est désormais nécessaire de pouvoir classifier les livres du catalogue.
Chaque livre doit se voir attribuer une **Catégorie** obligatoire parmi les valeurs suivantes : 
- **ENFANT** : Destiné aux plus jeunes.
- **TOUS_PUBLICS** : Accessible à tous.
- **ADULTE** : Contenu réservé aux personnes majeures.

## Objectif de l'exercice (TDD Strict)
Vous allez devoir implémenter cette nouvelle User Story en appliquant rigoureusement le cycle **TDD Strict** (Red - Green - Refactor) dans une approche **Boîte Blanche (White Box)**.

1. **🔴 RED** : Écrire un test (ou adapter un test existant) dans `BookTest` pour vérifier que la catégorie est bien assignée au livre. Le test doit bien entendu **échouer** ou le code ne pas compiler.
2. **🟢 GREEN** : Écrire le code de production minimum pour faire passer le test avec succès (modifier l'entité `Book`).
3. **🔵 REFACTOR** : Mettre au vert le reste du projet (tests unitaires et services) impacté par ce changement.

---

## Étude d'impact sur la Boîte Blanche (White Box)

En *Boîte Blanche*, la stratégie de test instancie massivement les entités dans chaque fichier de test (via constructeurs), et utilise de nombreux Mocks (Mockito) pour isoler les composants.

**Impact attendu : Fort**  
Changer le constructeur de l'entité `Book` (pour y inclure la catégorie) va instantanément générer un nombre important d'erreurs de compilation en chaîne dans pratiquement tous vos `*Test.java` (`BookTest`, `BookServiceTest`, `LoanTest`, `LoanServiceTest`, etc.). Vous allez expérimenter la "test fragility".

<details>
<summary>💡 En cas de blocage (Solution détaillée pour White Box)</summary>

**📋 Instructions précises pour implémenter l'US 1 :**

1. **Création du type** : Créez une `enum Categorie { ENFANT, TOUS_PUBLICS, ADULTE }` dans le package `org.example.biblio.domain`.
2. **Modification du Domaine** : Dans `Book.java`, ajoutez le champ `private Categorie categorie;` (ou `private final` selon votre conception) et modifiez le constructeur `public Book(String isbn, String titre, String auteur, Categorie categorie)`.
3. **Résolution des erreurs de compilation (Le Mur Rouge)** :
   Votre IDE devrait afficher de nombreuses erreurs. Vous devez corriger chaque instanciation de `Book` dans le dossier `src/test/java` :
   - `BookTest.java` : Ajoutez `Categorie.TOUS_PUBLICS` (ou la catégorie appropriée) à chaque `new Book(...)`.
   - `BookServiceTest.java` : Faites de même (ex: modifier l'appel stubbé dans `when()`).
   - `LoanTest.java` : Ajoutez une catégorie factice au livre créé pour tester l'emprunt.
   - `LoanServiceTest` (si testant l'orchestration) : Idem.
4. **Mise à jour des Ports et Services** : 
   - Modifiez la signature dans `BookUseCase.java` : `Book ajouterLivre(String isbn, String titre, String auteur, Categorie categorie);`
   - Modifiez l'implémentation dans `BookService.java` pour passer la catégorie au moment du `new Book(...)`.
5. **Mise à jour du Controller (Exposition)** :
   - Dans `BookController.java`, la méthode d'ajout (`POST`) doit maintenant extraire la valeur `categorie` du JSON (ajoutez le champ dans votre DTO si vous en avez un, ou en tant que paramètre). Appelez `bookUseCase.ajouterLivre(..., categorie)`.
6. **Mise à jour du DataSeeder (Configuration)** :
   - Dans `DataSeeder.java`, modifiez les appels `bookUseCase.ajouterLivre(...)` pour inclure les catégories (ex: attribuer `ENFANT` ou `TOUS_PUBLICS` aux livres démo existants).
</details>

---
> **Prêts pour le Dojo ?** Assurez-vous d'être sur la branche `dojo` et développez l'US 1 avec le cycle RED-GREEN-REFACTOR !
