# Débriefing US 4 - Équipe White Box

L'ajout de l'US 4 a mis en lumière les limites de l'approche Mockist lorsque l'orchestration se complexifie. 
Pour autoriser un emprunt, le `LoanService` doit désormais :
1. Chercher si le parent a des enfants via `AdherentPort.findByAdulteResponsableId`.
2. Pour chaque enfant trouvé, vérifier les retards via `LoanPort.hasOverdueLoans`.

Dans notre test unitaire `LoanServiceTest`, cela s'est traduit par un "Arrange" très verbeux (Setup). Nous avons dû configurer de multiples Mocks avec `when(...).thenReturn(...)` pour simuler le retour des enfants, puis simuler la présence de retards.
Plus le code métier s'enchaîne, plus l'échafaudage de Mocks devient lourd et fragile, couplant fortement les tests à l'implémentation interne de l'orchestration.
