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


## 3. Critères de revue

Avant toute fusion dans `main`, une autre personne relit la branche : Pull Request, Merge Request, ou `git diff main..nom-de-branche` s'il n'y a pas de plateforme. Le relecteur vérifie que :

- le changement correspond à ce qui était annoncé, sans fichier en trop ;
- les messages de commits respectent la section 2 ;
- le contenu est clair pour une personne extérieure au projet ;
- aucun secret ni information sensible n'apparaît ;
- la branche part de la dernière version de `main`.

Le relecteur valide, ou demande des corrections. L'auteur corrige sur la même branche, puis redemande une relecture.

## 4. Traitement des conflits

Un conflit survient quand deux personnes modifient les mêmes lignes d'un même fichier.

1. Depuis sa branche, récupérer la dernière version de `main` : `git pull origin main`.
2. Ouvrir les fichiers signalés et repérer les marqueurs `<<<<<<<`, `=======` et `>>>>>>>`.
3. Garder la bonne version ou combiner les deux, puis supprimer les marqueurs.
4. Marquer le conflit comme résolu avec `git add <fichier>`, puis `git commit`.
5. En cas de doute, contacter l'auteur de l'autre modification avant de trancher.
6. Ne jamais utiliser `git push --force` sur `main`.

## 5. Definition of Done

Un travail est terminé quand :

- [ ] il a été réalisé sur une branche dédiée, nommée selon la section 1 ;
- [ ] ses commits sont atomiques, avec des messages explicites ;
- [ ] il a été relu et validé par une autre personne ;
- [ ] il est fusionné dans `main`, et `main` est publiée sur le dépôt central ;
- [ ] un clone neuf du dépôt restitue les fichiers et l'historique ;
- [ ] la documentation (README, charte) est à jour.