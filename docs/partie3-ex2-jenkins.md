# Partie 3 - Exercice 2 : Intégration continue avec Jenkins

## 1. Questions de compréhension

### 1.1. Intégration continue (CI), livraison continue et déploiement continu (CD)
- **Intégration continue (CI)** : intégrer fréquemment le code dans le dépôt partagé et exécuter automatiquement compilation et tests à chaque changement pour détecter tôt les régressions.
- **Livraison continue (CD - Continuous Delivery)** : maintenir en permanence une version packagée et testée prête à être mise en production, avec déclenchement manuel ou validé de la mise en ligne.
- **Déploiement continu (CD - Continuous Deployment)** : pousser automatiquement en production chaque modification qui a passé avec succès l'ensemble des vérifications automatisées, sans validation humaine.

### 1.2. Rôle du `Jenkinsfile`
- Définir le pipeline sous forme de code (*Pipeline as Code*) versionné dans Git avec le projet.
- Décrire les étapes (`stages`), les commandes (`steps`) et les déclencheurs (`triggers`) de façon reproductible et traçable dans l'historique Git.

### 1.3. Pourquoi exécuter les tests avant toute étape de déploiement ?
- Éviter qu'un code qui ne compile pas ou qui casse les règles métier (validation, classement, arrivée) n'atteigne l'environnement de déploiement ou d'exécution.
- Garantir un critère objectif d'arrêt (`exit code != 0`) en cas d'erreur.
