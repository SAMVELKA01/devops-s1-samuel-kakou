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
git clone https://github.com/SAMVELKA01/devops-s1-samuel-kakou.git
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

Dépôt GitHub public : https://github.com/SAMVELKA01/devops-s1-samuel-kakou (remote `origin`).

Pendant l'activité 1, le dépôt central était un dépôt bare local, conservé sous le nom de remote `central-local`. Pour l'activité 2, le dépôt a été publié sur GitHub afin que Jenkins puisse le récupérer.

## Contributeurs

- Samuel Kakou

## Projet Maven (activité 2 : intégration continue)

Le dépôt contient aussi un petit projet Java construit avec Maven. Jenkins le récupère et le construit à chaque nouveau commit.

| Chemin | Rôle |
|---|---|
| `pom.xml` | Configuration Maven (Java 21, JUnit 5) |
| `src/main/java/ci/devops/Calculatrice.java` | Code de l'application |
| `src/test/java/ci/devops/CalculatriceTest.java` | Tests unitaires (5 tests) |

Construire et tester en local (JDK 21 et Maven 3.9 ou plus récent) :

```bash
mvn clean package
```

Les tests s'exécutent, puis le fichier `target/calculatrice-ci-1.0.0-SNAPSHOT.jar` est créé.
