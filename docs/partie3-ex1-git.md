# Partie 3 - Exercice 1 : Gestion du code et suivi (Git / GitHub)

## Questions de compréhension

### 1. Working directory, staging area et dépôt local Git
- **Working directory** : répertoire de travail où se trouvent les fichiers modifiés ou créés sur le disque.
- **Staging area (index)** : zone de préparation (`git add`) qui sélectionne les changements exacts destinés au prochain commit.
- **Dépôt local Git (`.git`)** : base locale qui enregistre l'historique complet des commits validés (`git commit`).

### 2. Différence entre `git commit` et `git push`
- **`git commit`** enregistre un instantané des modifications indexées **uniquement dans le dépôt local**.
- **`git push`** envoie les commits locaux **vers le dépôt distant** (par exemple `origin` sur GitHub) afin de les partager ou les sauvegarder.

### 3. Pourquoi utiliser plusieurs branches dans un projet collaboratif ?
- Isoler chaque fonctionnalité, correction ou documentation (`feature/*`, `chore/*`, `docs/*`) sans casser `main` ou `develop`.
- Faciliter la relecture via les Pull Requests et limiter les conflits entre membres de l'équipe.
- Conserver un historique clair et traçable par branche et par commit.

### 4. Différence entre Git et GitHub
- **Git** est le logiciel décentralisé de gestion de versions en ligne de commande exécuté en local.
- **GitHub** est une plateforme web qui héberge les dépôts Git distants et fournit des outils collaboratifs (Pull Requests, Issues, GitHub Projects, Actions).
