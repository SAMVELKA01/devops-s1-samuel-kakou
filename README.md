# devops-s1-samuel-kakou

Projet réalisé dans le cadre du cours DevOps (semaine 1, activité n°1 : Git collaboratif).
Il contient une mini-charte de collaboration et montre un travail par branche, avec revue et fusion contrôlée dans `main`.

## Contenu du dépôt

| Chemin | Rôle |
|---|---|
| `README.md` | Présentation du projet (ce fichier) |
| `docs/charte-collaboration.md` | Règles de travail en équipe : branches, commits, revue, conflits, Definition of Done |
| `docs/retour-experience.md` | Retour d'expérience sur l'activité |
| `preuves/` | Captures d'écran : historique, branches et distant, clone de vérification |

## Prérequis

- Git 2.x installé (vérifier avec `git --version`)
- Un terminal : Git Bash sous Windows, Terminal sous macOS ou Linux
- Un éditeur de texte, par exemple VS Code

## Commandes de démarrage

Cloner le dépôt :

```bash
git clone /c/devops-s1/partie-b/central/devops-s1-samuel-kakou.git
cd devops-s1-samuel-kakou
```

Consulter l'historique :

```bash
git log --graph --oneline --all --decorate
```

Proposer une modification :

```bash
git switch -c feature/nom-de-la-fonctionnalite
git add <fichiers>
git commit -m "Message explicite"
git push -u origin feature/nom-de-la-fonctionnalite
```

## Dépôt distant

Le dépôt central est un dépôt bare local : `C:/devops-s1/partie-b/central/devops-s1-samuel-kakou.git`.
Aucune plateforme distante (GitHub, GitLab) n'a été utilisée.

## Contributeurs

- Samuel Kakou