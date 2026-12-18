

# nom du projet: devops-s1-signo-aviet

Dépôt d'exercice DevOps S1 : mise en place d'une mini-charte de collaboration Git.

## Prérequis

- Git 2.30 ou supérieur
- Un terminal Bash (Git Bash sous Windows)
- Un éditeur de texte
- avoir les prérequis du niveau avancé du module developpeur mobile ou web

## Démarrage

mkdir -p /c/devops-s1/central /c/devops-s1/verification
git init --bare --initial-branch=main /c/devops-s1/central/devops-s1-signo-aviet.git

cd /c/devops-s1
mkdir devops-s1-signo-aviet 
 cd devops-s1-signo-aviet
git init -b main
git config user.name "nom"
git config user.email "mail"
git remote add origin /c/devops-s1/central/devops-s1-signo-aviet.git

La charte est dans `docs/charte-collaboration.md`, le retour d'expérience dans `docs/retour-experience.md`.

## Contributeurs

- Aviet Signo Marceline (auteur)
