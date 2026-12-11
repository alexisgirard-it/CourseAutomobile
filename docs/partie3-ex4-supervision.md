# Partie 3 - Exercice 4 : Exploitation, supervision et analyse

## Questions de compréhension

### 1. Distinction entre les phases Deploy, Operate et Monitor
- **Deploy** : construire l'image Docker (`course-automobile`) et lancer le conteneur dans l'environnement cible après validation des tests.
- **Operate** : suivre et piloter le fonctionnement courant du conteneur, par exemple vérifier son état (`docker ps -a`), contrôler son code de sortie, ou l'arrêter et le redémarrer.
- **Monitor** : observer l'exécution et consulter les journaux (`docker logs`) pour vérifier le résultat de la simulation et repérer les erreurs.

### 2. Pourquoi les logs sont-ils essentiels au diagnostic ?
- Les logs gardent la trace de ce que l'application a affiché pendant son exécution (tours de la course, classement final, ou exceptions Java en cas de problème).
- Comme ils restent consultables même une fois le conteneur arrêté, ils permettent d'identifier rapidement la cause d'un problème sans avoir à deviner ce qui s'est passé.

### 3. L'arrêt d'un conteneur après une course signifie-t-il nécessairement un échec ?
- Non. Un conteneur Docker s'arrête dès que son processus principal se termine.
- Ici, le programme lancé en mode `--auto` réalise une simulation complète puis quitte normalement après avoir affiché le classement final. C'est le **code de sortie** qui indique si l'exécution a réussi : `0` (`Exited (0)`) correspond à un arrêt normal sans erreur, alors qu'un code non nul indique un échec.
