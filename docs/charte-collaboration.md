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
