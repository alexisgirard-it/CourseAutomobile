# Partie 3 - Exercice 3 : Gestion des versions et déploiement Docker

## Questions de compréhension

### 1. Différence entre une image Docker et un conteneur Docker
- Une **image Docker** est un modèle en lecture seule qui regroupe l'environnement et les fichiers nécessaires à l'application (ici le JDK 17, le code compilé et la commande de lancement).
- Un **conteneur Docker** est une instance créée à partir de cette image, avec son propre état et son propre cycle de vie (démarré, arrêté, redémarré ou supprimé). Plusieurs conteneurs indépendants peuvent être lancés à partir d'une même image `course-automobile`.

### 2. Rôle du `Dockerfile`
- Le `Dockerfile` décrit, sous forme d'instructions versionnées dans Git, les étapes de construction de l'image : image de base (`FROM`), dossier de travail (`WORKDIR`), copie des sources (`COPY`), compilation avec `javac` (`RUN`) et commande par défaut (`CMD`).
- Il garantit que l'image peut être reconstruite de façon identique sur n'importe quelle machine.

### 3. Pourquoi utiliser Docker plutôt qu'exécuter directement l'application sur la machine hôte ?
- Le conteneur embarque la version de Java et la configuration attendues : l'application tourne de la même façon chez tous les membres du groupe et dans le pipeline, sans dépendre de l'installation locale du JDK.
- L'exécution reste isolée du système hôte, ce qui évite les conflits de versions et facilite le déploiement.
