# Retour d'expérience

**Difficulté rencontrée.** Mon clone de vérification était vide : Git affichait « remote HEAD refers to nonexistent ref » et la branche `master` ne contenait aucun commit. Le dépôt central avait été créé automatiquement par un `git push`, sans `git init --bare`, et son HEAD pointait donc sur `master` alors que j'avais poussé `main`. J'ai aussi lancé des commandes Git hors d'un dépôt, ce qui a provoqué une erreur de propriété sur `C:/`.

**Méthode de résolution.** J'ai lu chaque message d'erreur, listé les branches avec `git branch -a`, puis interrogé directement le dépôt central avec `git symbolic-ref HEAD`. J'ai ensuite recréé le dépôt bare avec l'option `--initial-branch=main` et refait le clone pour vérifier le résultat.

**Pratique DevOps retenue.** La vérification systématique : un clone dans un répertoire neuf prouve que le dépôt distant est réellement exploitable, indépendamment de ma machine de travail. Je retiens aussi le travail par branches courtes, les commits atomiques et la revue avant fusion, qui rendent l'historique lisible et les erreurs faciles à localiser.
