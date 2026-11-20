# Partie 1, exercice 1 — Analyse et spécification des besoins

## 1. Acteurs

L’**organisateur** gère les voitures depuis le menu. Il choisit celles qui participent à la course, donne le départ et consulte le classement.

En mode automatique, un **programme externe** peut aussi donner le départ depuis la ligne de commande. C’est ainsi que Jenkins lancera une course prédéfinie dans la partie 3.

## 2. Fonctionnalités par domaine

| Domaine | Ce que l’application permet de faire |
| --- | --- |
| F1 · Voitures | Enregistrer une voiture, afficher la liste ou rechercher une fiche par identifiant. Modifier ou supprimer une fiche quand la voiture est libre. |
| F2 · Configuration | Créer une course, fixer sa distance, choisir les participantes et consulter la configuration avant le départ. |
| F3 · Simulation | Démarrer depuis le menu ou en mode automatique, afficher les distances à chaque tour et détecter la fin de la course. |
| F4 · Résultats | Afficher le gagnant, le classement, les distances finales et le nombre de tours. Revoir les résultats depuis le menu. |
| F5 · Erreurs | Expliquer une saisie incorrecte ou une opération interdite et permettre à l’utilisateur de poursuivre. |

## 3. Exigences fonctionnelles

| Identifiant | Domaine | Règle à respecter |
| --- | --- | --- |
| EF-01 | F1, F5 | Pour enregistrer une voiture, l’organisateur saisit son identifiant, son nom, sa marque et sa vitesse en km/tour. L’application refuse un identifiant déjà pris ou une vitesse inférieure ou égale à zéro. |
| EF-02 | F1 | Dès son inscription à la course courante, une voiture reste consultable mais sa fiche ne peut plus être modifiée ni supprimée. Cette restriction prend fin quand la course se termine ou est remplacée. |
| EF-03 | F2, F5 | Une course possède un identifiant, un nom et une distance strictement positive en kilomètres. L’application gère une seule course à la fois. La création d’une nouvelle course valide remplace la précédente. |
| EF-04 | F2 | L’organisateur choisit les participantes parmi les voitures enregistrées. Si une voiture est déjà inscrite, l’application refuse la seconde inscription. |
| EF-05 | F2, F5 | Avant le départ, l’organisateur peut consulter la distance et la liste des participantes. Le départ exige au moins deux voitures distinctes. |
| EF-06 | F3 | Chaque voiture part de zéro. À chaque tour, elle avance de sa vitesse en km/tour. Dès qu’elle atteint la ligne, sa distance affichée reste égale à la longueur de la course. |
| EF-07 | F3 | La simulation continue jusqu’à l’arrivée de la dernière voiture. Son tour d’arrivée donne le nombre total de tours. |
| EF-08 | F3 | En mode automatique, l’application lance une course prédéfinie et affiche son classement sans demander de saisie. |
| EF-09 | F4 | Le classement suit l’ordre des tours d’arrivée. Si deux voitures finissent au même tour, celle dont le temps théorique est le plus court passe devant. Ce temps vaut la distance totale divisée par la vitesse. Si les temps sont égaux, le plus petit identifiant passe devant. |
| EF-10 | F4 | Les résultats indiquent le gagnant et le nombre total de tours, puis, pour chaque voiture, son rang, sa distance finale et son tour d’arrivée. |
| EF-11 | F4 | Le classement reste consultable depuis le menu jusqu’à la création d’une nouvelle course. |
| EF-12 | F5 | Si l’utilisateur saisit une lettre ou un numéro absent du menu, l’application explique l’erreur et lui permet de refaire son choix. |

## 4. Exigences non fonctionnelles

| Identifiant | Qualité | Critère vérifiable |
| --- | --- | --- |
| ENF-01 | Fiabilité | À configuration identique, trois exécutions séquentielles donnent le même classement et les mêmes nombres de tours, y compris en cas d’égalité de vitesse. |
| ENF-02 | Maintenabilité | La règle de classement séquentiel est définie à un seul endroit et peut être testée directement à partir des données d’une course, sans passer par le menu. |
| ENF-03 | Utilisabilité | Pour chacune des erreurs de vitesse, de distance et de doublon, le message affiché désigne le champ en cause et indique la correction attendue. |
| ENF-04 | Portabilité | Depuis un terminal Linux équipé d’un JDK, les sources doivent pouvoir être compilées avec `javac`, puis la course automatique exécutée avec `java`, sans recours à un IDE. |

## 5. Scénarios d’utilisation

### Scénario 1 — Créer et configurer une course

**Acteur et préconditions.** L’organisateur se trouve dans le menu. Les voitures V01 (45 km/tour), V02 (50), V03 (50) et V04 (30) sont déjà enregistrées.

**Déroulement nominal**

1. L’organisateur choisit de créer une course. Il saisit l’identifiant C01, le nom « Circuit court » et une distance de 90 km.
2. L’application vérifie la distance et crée la course courante.
3. L’organisateur sélectionne successivement V04, V03, V01 et V02 dans la liste des voitures disponibles.
4. L’application enregistre chaque inscription et affiche le récapitulatif. L’organisateur vérifie le nom de la course, sa distance et les quatre identifiants avant de revenir au menu.

**Situations d’erreur.** À l’étape 2, une distance nulle ou négative entraîne un message demandant une valeur positive. La course précédente reste disponible jusqu’à une création valide. À l’étape 3, une voiture inconnue ou déjà inscrite est refusée. Les autres inscriptions sont conservées.

**Postconditions.** C01 est la seule course courante. Ses quatre participantes sont inscrites et le départ est possible. Jusqu’à la fin de C01 ou à son remplacement, l’organisateur peut consulter leurs fiches, mais toute tentative de modification ou de suppression est refusée.

### Scénario 2 — Lancer une course et consulter le classement

**Acteur et préconditions.** L’organisateur a configuré C01 comme dans le scénario 1. La course n’a pas démarré.

**Déroulement nominal**

1. L’organisateur choisit de démarrer C01. L’application valide la configuration et initialise les distances à zéro.
2. Au premier tour, elle affiche 45 km pour V01, 50 km pour V02 et V03 et 30 km pour V04.
3. Au deuxième tour, V01, V02 et V03 atteignent l’arrivée. Chacune affiche 90 km. V04 est à 60 km.
4. Au troisième tour, seule V04 avance. Elle atteint 90 km et la simulation se termine.
5. L’application annonce V02 gagnante et affiche le classement attendu ci-dessous. Depuis le menu, l’organisateur demande à revoir les résultats et retrouve les mêmes valeurs.

| Rang attendu | Voiture | Temps théorique | Tour d’arrivée | Distance finale |
| --- | --- | --- | --- | --- |
| 1 | V02 | 90 ÷ 50 = 1,8 tour | 2 | 90 km |
| 2 | V03 | 90 ÷ 50 = 1,8 tour | 2 | 90 km |
| 3 | V01 | 90 ÷ 45 = 2 tours | 2 | 90 km |
| 4 | V04 | 90 ÷ 30 = 3 tours | 3 | 90 km |

V02 et V03 précèdent V01 grâce au temps théorique. L’identifiant départage V02 et V03, même si V03 a été inscrite avant V02. La course dure trois tours.

**Situations d’erreur.** À l’étape 1, si la course n’existe pas ou compte moins de deux inscrites, le départ est refusé et le motif est affiché. Si l’organisateur demande les résultats avant la fin d’une course, le menu lui indique qu’aucun classement final n’est disponible.

**Postconditions.** La course est terminée. Les voitures peuvent de nouveau être modifiées ou supprimées. Le classement et les valeurs de cette course restent consultables jusqu’à la création de la suivante.
