# Retour d'expérience

## Difficulté rencontrée

Ma principale difficulté a été la configuration de mon identité Git. J'ai saisi `git config --global user.name Samuel kakou` sans guillemets. Git a pris « kakou » pour un argument supplémentaire et a créé deux valeurs `user.name`. La commande suivante a échoué avec l'erreur « cannot overwrite multiple values ». J'ai aussi été surpris par le dépôt central bare : `git status` y renvoie une erreur et aucun fichier du projet n'y apparaît.

## Méthode de résolution

J'ai lu le message d'erreur, puis affiché la configuration avec `git config --global --list` pour constater le doublon. J'ai supprimé les deux valeurs avec `--unset-all`, puis enregistré à nouveau mon nom entre guillemets. Pour le dépôt bare, j'ai compris qu'il n'a pas de working tree : j'ai vérifié son contenu avec `git log` et `git ls-tree`, puis avec un clone de vérification. Sans pair disponible pour la revue, j'ai relu le `git diff main..feature/charte-collaboration` selon les critères de la charte et conservé ce diff dans `preuves/revue-diff.txt`.

## Pratique DevOps retenue

Je retiens le travail par branche courte avec revue avant fusion. La branche `main` reste stable, chaque changement est relu, et le commit de fusion laisse une trace vérifiable par un tiers. Les commits atomiques rendent l'historique lisible : chaque ligne du journal correspond à une intention claire.