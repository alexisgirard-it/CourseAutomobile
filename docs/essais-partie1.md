# Partie 1 — Essais de l’application console

| Cas testé | Données saisies | Résultat attendu | Résultat obtenu |
| --- | --- | --- | --- |
| Choix invalide | `abc`, puis `99` | Refuser les deux choix et revenir au menu. | Deux messages « Choix invalide ». L’ajout suivant fonctionne. |
| Ajout et recherche | Ajouter V01, Alpine, Renault, à 45 km/tour. Afficher la liste et rechercher V01. | Retrouver les quatre champs de V01. | La liste et la recherche affichent la même fiche. |
| Modification et suppression | Renommer V01 en Alpine A110 à 48,5 km/tour, puis la supprimer. | Mettre à jour la fiche, puis retirer V01 de la liste. | La nouvelle fiche affiche 48,5 km/tour. Après suppression, V01 est introuvable. |
| Identifiant en double | Ajouter une deuxième voiture avec l’identifiant V01. | Refuser le doublon et garder la première fiche. | « Identifiant déjà utilisé : V01. » L’Alpine est toujours à 45 km/tour. |
| Vitesse invalide | Essayer `0`, `-5` et `vite` comme vitesse. | Refuser l’ajout avec un message sur la vitesse. | Zéro et −5 sont refusés. Pour `vite`, le menu demande un nombre. |
| Configuration et inscriptions | Créer C01 sur 90 km. Saisir V04, V04, puis V99. Consulter la configuration. | Inscrire V04 une seule fois et refuser V99. | Le récapitulatif de C01 affiche 90 km et une seule inscrite, V04. |
| Départ avec une seule voiture | Avec V04 seule, choisir `7`, puis `8`. | Refuser le départ et la consultation des résultats. | Le menu demande au moins deux voitures. Le classement reste indisponible. |
| Protection d’une voiture inscrite | Tenter de modifier la vitesse de V04 puis de supprimer sa fiche. | Refuser les deux actions avant la fin de la course. | Le menu indique que V04 est inscrite à une course non terminée. Sa vitesse reste à 30 km/tour. |
| Course et classement | V01 à 45, V02 et V03 à 50, V04 à 30 km/tour. Ajouter V03, V01 et V02 aux inscrites de C01. Lancer la course, puis choisir `8`. | V02, V03 et V01 arrivent au tour 2 dans cet ordre. V04 arrive au tour 3. | V04 est à 60 km au tour 2, les trois autres à 90 km. Le classement s’affiche deux fois dans l’ordre attendu. |
| Distance invalide | Tenter de créer C02 avec `0`, `-10` ou `cent`. | Refuser chaque saisie et conserver C01. | Les trois tentatives échouent. La configuration affichée reste celle de C01. |
| Résultats après modification | Après l’arrivée, modifier V02, supprimer V03 et consulter le classement. | Autoriser les changements et conserver les résultats de C01. | Les changements réussissent. Le classement affiche encore les fiches utilisées pendant la course. |
| Remplacement de la course | Créer C02 sur `120,5` km et choisir `8`. | Afficher C02 comme course courante. Le classement de C01 n’est plus accessible. | C02 affiche 120,5 km et zéro inscrite. Le menu indique que le classement de C02 sera disponible après l’arrivée. |
| Mode automatique | Lancer avec `--auto` et l’entrée standard fermée. | Terminer la course sans saisie. | Aucun menu ne s’affiche. V02 gagne et la course se termine au bout de trois tours. |
