# Charte de collaboration

Cette charte fixe les règles de travail sur ce dépôt. Elle s'applique à toute personne qui contribue au projet.

## 1. Convention de nommage des branches

- `main` est la branche principale. Elle ne contient que du travail relu et validé. Personne ne fait de commit directement dessus.
- Chaque travail se fait sur une branche courte, créée à partir d'un `main` à jour.
- Format : `type/description-courte`, en minuscules, avec des tirets, sans accents ni espaces.

| Préfixe | Usage | Exemple |
|---|---|---|
| `feature/` | Nouvelle fonctionnalité ou nouveau contenu | `feature/charte-collaboration` |
| `fix/` | Correction d'une erreur | `fix/lien-readme` |
| `docs/` | Documentation uniquement | `docs/mise-a-jour-prerequis` |

- Une branche fusionnée n'est plus modifiée. Elle peut ensuite être supprimée.

## 2. Règles de commits

- Un commit = une intention. On ne mélange pas deux changements sans rapport dans le même commit.
- Le message commence par un verbe à l'infinitif et dit ce que fait le commit : `Ajouter le README du projet`, `Corriger le lien vers la charte`.
- Le message est court (environ 50 caractères), précis et en français. Les messages vagues comme `modif`, `update` ou `test` sont interdits.
- Avant chaque commit, on vérifie ce qui part avec `git status` et `git diff --cached`.
- Aucun mot de passe, token, clé ou donnée personnelle ne doit apparaître dans un commit.