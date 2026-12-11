# Charte de collaboration

## 1. Convention de nommage des branches

- `main` : branche stable, toujours livrable.
- `feature/<sujet>` : nouvelle fonctionnalité ou document.
- `fix/<sujet>` : correction d'un défaut.
- `docs/<sujet>` : documentation seule.
- Noms en minuscules, mots séparés par des tirets, sans accent.

## 2. Règles de commits

- Un commit = un changement logique unique (commit atomique).
- Message à l'impératif, 72 caractères maximum sur la première ligne.
- Format recommandé : `type: description` (types : feat, fix, docs, refactor, chore).
- Jamais de commit direct sur `main`.
- Ne pas mélanger plusieurs sujets dans un même commit.

## 3. Critères de revue

- Le changement répond à l'objectif annoncé et rien d'autre.
- Les commits sont atomiques et leurs messages sont clairs.
- Aucun fichier inutile ou temporaire n'est ajouté.
- Le contenu est relu (orthographe, cohérence, liens).
- Le relecteur laisse au moins un commentaire écrit : approbation ou demande de modification.

## 4. Traitement des conflits

1. Mettre à jour sa branche : `git fetch origin` puis `git merge origin/main`.
2. Ouvrir les fichiers en conflit et choisir le contenu correct (marqueurs `<<<<<<<`, `=======`, `>>>>>>>`).
3. Se concerter avec l'autre auteur si l'arbitrage n'est pas évident.
4. Tester ou relire, puis `git add` et commiter la résolution.
5. Ne jamais forcer un push (`--force`) sur une branche partagée.

## 5. Definition of Done

- La branche est publiée sur le dépôt distant.
- Le changement a été relu par au moins un pair.
- La fusion dans `main` est faite sans conflit non résolu.
- `main` est publiée et un clone neuf contient les fichiers et l'historique attendus.
- Les preuves demandées sont archivées dans `preuves/`.
