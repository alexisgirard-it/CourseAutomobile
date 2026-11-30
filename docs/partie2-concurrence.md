# Partie 2 - Programmation concurrente : Questions de compréhension

## Exercice 1 - Création et exécution des threads

### 1. Quelle est la différence entre les méthodes start() et run() ?
- `start()` lance un nouveau thread d'exécution en Java et demande à la JVM d'exécuter `run()` dans ce thread en parallèle de celui qui a fait l'appel. On ne peut appeler `start()` qu'une seule fois sur une même instance de `Thread` (sinon une `IllegalThreadStateException` est levée).
- `run()` correspond simplement au corps de la tâche à exécuter (ici la progression de la voiture). Si on appelle `run()` directement comme une méthode classique, aucun nouveau thread n'est créé : le traitement tourne de façon séquentielle dans le thread courant.

### 2. Pourquoi l'ordre d'affichage des voitures peut-il changer d'une exécution à l'autre ?
L'ordre d'affichage et d'avancement dépend de l'ordonnanceur (scheduler) de la JVM et du système d'exploitation, ainsi que du contexte d'exécution (charge du CPU, petites variations temporelles lors de `Thread.sleep()`, disponibilité des ressources). Comme chaque voiture évolue dans son propre thread, l'entrelacement des exécutions et des `println` n'est pas déterministe d'un lancement à l'autre.

### 3. Que se passe-t-il lorsqu'un thread exécute Thread.sleep() ?
Quand un thread exécute `Thread.sleep(millis)`, il suspend son activité pendant la durée indiquée (par exemple pour simuler le temps entre deux déplacements). Il passe alors de `RUNNABLE` à `TIMED_WAITING`, ce qui libère le CPU pour les autres threads, puis redevient éligible (`RUNNABLE`) une fois le délai écoulé ou s'il est interrompu (ce qui déclenche une `InterruptedException`).

--------

## Exercice 2 - Synchronisation des threads

### 1. Qu'est-ce qu'une ressource partagée ? Identifier une ressource partagée dans l'application.
Une ressource partagée est un objet, une donnée ou une structure accessible en lecture et/ou en écriture par plusieurs threads en même temps.
Dans notre application, la liste/structure du classement partagé (où chaque thread inscrit la voiture à son arrivée) est une ressource partagée. La sortie standard (`System.out`) est aussi partagée entre les threads lorsqu'ils affichent leur progression.

### 2. Expliquer la notion de race condition. Quel problème pourrait survenir si plusieurs threads modifiaient simultanément le classement ?
Une *race condition* (condition de concurrence) arrive lorsque le comportement ou le résultat d'un programme dépend de l'ordre non maîtrisé dans lequel plusieurs threads accèdent à une ressource partagée et la modifient.
Si plusieurs threads écrivent dans le classement sans synchronisation :
- l'ordre d'arrivée enregistré peut être faussé ;
- une voiture peut être ajoutée en double ou un ajout peut être perdu/écrasé ;
- une collection non thread-safe (comme une `ArrayList` classique) peut voir son état interne corrompu ou lever des exceptions.

### 3. Quel est le rôle de synchronized ? Pourquoi est-il nécessaire dans cette application ?
Le mot-clé `synchronized` garantit l'exclusion mutuelle (un seul thread à la fois exécute la section critique associée à un verrou/moniteur donné) ainsi que la visibilité des changements en mémoire entre threads.
Dans la course concurrente, il est indispensable pour rendre atomique l'enregistrement d'une voiture dans le classement partagé (et éviter les doublons ou accès concurrents dangereux).

### 4. Quelle est la différence entre une méthode synchronisée et un bloc synchronisé ?
- Une méthode synchronisée protège tout le bloc de la méthode en utilisant le verrou de l'objet courant (`this`) pour une méthode d'instance, ou de l'objet `Class` pour une méthode `static`.
- Un bloc synchronisé (`synchronized (monVerrou) { ... }`) ne protège qu'une zone précise du code sur un verrou explicite. Cela permet d'être plus fin sur la section critique, de limiter l'attente des autres threads et de réduire les risques de *deadlock*.

### 5. Lancer plusieurs fois une course avec deux voitures de même vitesse. Le classement est-il toujours le même ? Comparer avec la règle de départage de la partie 1 et expliquer la différence.
Avec deux voitures de même vitesse en partie 2, le classement n'est pas forcément identique à chaque exécution : il dépend de l'ordre réel d'arrivée constaté au moment de l'exécution concurrente (ordonnancement des threads, délais).
En partie 1 (simulation séquentielle), l'exécution est déterministe tour par tour et les égalités sur le tour d'arrivée sont départagées selon une règle déterministe : le temps d'arrivée théorique (`distance totale / vitesse`), puis l'identifiant de la voiture. En partie 2, le classement reflète l'ordre effectif d'arrivée des threads plutôt qu'un calcul théorique déterministe.

--------

## Exercice 3 - Coordination et cycle de vie des threads

### 1. Quel est le rôle de join() ? Que pourrait-il se passer si cette méthode n'était pas utilisée ?
`join()` permet au thread appelant (par exemple `main`) d'attendre qu'un autre thread ait fini son exécution avant de continuer.
Sans `join()`, le thread principal peut poursuivre tout de suite et afficher le classement final alors que certaines voitures n'ont pas encore fini la course (classement incomplet ou affiché trop tôt).

### 2. Quelle est la différence entre les états RUNNABLE, WAITING et TIMED_WAITING d'un thread Java ?
- `RUNNABLE` : le thread est prêt à tourner dans la JVM et attend que l'ordonnanceur lui attribue du temps CPU (ou est actuellement exécuté).
- `WAITING` : le thread attend sans limite de temps qu'un autre thread fasse une action (par exemple avec `join()` sans délai ou `wait()` sans timeout).
- `TIMED_WAITING` : le thread attend pendant une durée maximale fixée (par exemple `Thread.sleep(ms)`, `join(ms)` ou `wait(ms)`), puis reprend quand le délai expire ou en cas de notification/interruption.

### 3. Quelle est la différence entre sleep() et join() ?
`Thread.sleep(ms)` met en pause le thread courant pendant une durée fixe en millisecondes, sans dépendre de la fin d'un autre thread.
`t.join()` bloque le thread courant jusqu'à ce que le thread cible `t` se termine (ou jusqu'à l'expiration d'un délai si précisé).

--------

## Exercice 4 - Pool de threads avec ExecutorService

### 1. Quel est l'intérêt d'utiliser un pool de threads plutôt que de créer un nouveau thread pour chaque voiture ?
Utiliser un pool de threads permet de réutiliser des threads déjà créés au lieu d'en instancier/détruire à chaque fois (ce qui coûte du temps et de la mémoire), de borner le nombre de threads actifs pour ne pas surcharger le système, et de mieux organiser la soumission et le suivi des tâches.

### 2. Si 10 voitures participent à une course avec un pool de 3 threads, combien de tâches peuvent être exécutées simultanément par ce pool ? Que deviennent les autres tâches ? Dans ce cas, le classement obtenu reflète-t-il encore les vitesses des voitures ? Justifier.
Avec `Executors.newFixedThreadPool(3)`, au maximum 3 tâches tournent en même temps.
Les 7 autres tâches sont mises en attente dans la file d'attente du pool et démarrent au fur et à mesure qu'un des 3 threads se libère.
Le classement ne reflète plus uniquement la vitesse des voitures : comme les voitures en file d'attente partent plus tard, une voiture rapide qui a dû attendre qu'un thread se libère peut finir après une voiture plus lente lancée dès le début. L'ordre d'arrivée dépend donc aussi de l'ordre de prise en charge par les threads du pool.

### 3. Expliquer la différence entre shutdown() et shutdownNow().
- `shutdown()` arrête l'acceptation de nouvelles tâches mais laisse toutes les tâches déjà soumises (en cours et dans la file d'attente) se terminer normalement.
- `shutdownNow()` refuse les nouvelles tâches, renvoie/annule celles qui attendent encore dans la file sans les démarrer, et tente d'interrompre les threads actuellement en cours d'exécution.

### 4. Comparer les deux stratégies d'exécution utilisées dans le projet et préciser dans quels cas chacune pourrait être adaptée.
- Un thread par voiture (`new Thread`) : chaque voiture démarre immédiatement et court en parallèle dès le début ; c'est pertinent quand il y a peu de voitures et qu'on veut un départ simultané de tous les participants.
- Pool fixe de threads (`ExecutorService`) : le nombre de threads actifs est limité et les tâches supplémentaires attendent dans une file ; c'est plus adapté quand le nombre de tâches est important ou qu'il faut maîtriser strictement les ressources et le degré de concurrence.