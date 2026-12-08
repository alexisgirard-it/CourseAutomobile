# Partie 3 - Exercice 1 : Gestion du code et suivi (Git / GitHub)

## 1. Suivi des tâches (À faire / En cours / Terminé)

| Tâche | Responsable | État |
| :--- | :--- | :--- |
| Branches `main` et `develop` + `.gitignore` + modification sur branche dédiée (`ValidationEntrees`) + intégration `main` | Anistanroy | Terminé |
| Tests automatisés Java (partie 1) et `Jenkinsfile` (compilation `javac` + tests + déclenchement sur `main`) | Anistanroy | En cours |
| Tag `v1.0.0`, `Dockerfile`, image `course-automobile` et lancement conteneur | Alexis | À faire |
| Exploitation (`docker ps -a`, logs, code de sortie) et supervision | Alexis | À faire |
| Rédaction finale du rapport PDF et vidéo de 5 minutes | Anistanroy & Alexis | À faire |

## 2. Questions de compréhension

### 2.1. Working directory, staging area et dépôt local Git
- **Working directory** : répertoire de travail où se trouvent les fichiers modifiés ou créés sur le disque.
- **Staging area (index)** : zone de préparation (`git add`) qui sélectionne les changements exacts destinés au prochain commit.
- **Dépôt local Git (`.git`)** : base locale qui enregistre l'historique complet des commits validés (`git commit`).

### 2.2. Différence entre `git commit` et `git push`
- **`git commit`** enregistre un instantané des modifications indexées **uniquement dans le dépôt local**.
- **`git push`** envoie les commits locaux **vers le dépôt distant** (par exemple `origin` sur GitHub) afin de les partager ou les sauvegarder.

### 2.3. Pourquoi utiliser plusieurs branches dans un projet collaboratif ?
- Isoler chaque fonctionnalité, correction ou documentation (`feature/*`, `chore/*`, `docs/*`) sans casser `main` ou `develop`.
- Faciliter la relecture via les Pull Requests et limiter les conflits entre membres de l'équipe.
- Conserver un historique clair et traçable par branche et par commit.

### 2.4. Différence entre Git et GitHub
- **Git** est le logiciel décentralisé de gestion de versions en ligne de commande exécuté en local.
- **GitHub** est une plateforme web qui héberge les dépôts Git distants et fournit des outils collaboratifs (Pull Requests, Issues, GitHub Projects, Actions).
