##ARCHITECTURE DE BASE

L’architecture de base présente les changements suivants :

- Ajout des super classes ICoopEntity et MoveableICoopEntity pour y mettre les méthodes communes à tous les acteurs héritant respectivement de AreaEntity et MoveableAreaEntity.
- Ajout de l'interface ICoopActor pour faciliter la création des acteurs dans leurs aires et pour limiter l'interface d'utilisation aux méthodes nécessaires.

- Modification du fonctionnement des orbes: on a fait en sorte que les orbes puissent être ramassées dans l'inventaire et utilisées pour obtenir une protection de 10 secondes.
Ajout dans la classe Health pour pouvoir changer la couleur de la barre de vie si l'orbe est activée.

- Nous avons souvent utilisé un système de cooldown dans le code pour stopper les bugs liés aux spams de touches(notamment pour switchItem() et useItem()).

Quelques détails changés:
- les BombFoes résistent à l'eau.
- Les murs(de test) d'OrbWay pour montrer qu'un mur élémentaire bloque le joueur d'élément opposé ont été retirés.


##Extensions

- Ajout d'une mise en pause du jeu via la touche Escape.
- Ajout du reset d'inventaire au même état qu'à l'arrivée dans l'aire lors du reset d'Aire.
- Ajout de quelques dialogues.
- Le changement des Orbes décrit plus haut.
- Création de coffres (Classe Chest) permettant d'obtenir des items lorsqu'ils sont ouverts. ces derniers disparaissent une fois ouverts.
- Ajout d'un Diamant, héritant de ICoopCollectable et permettant de signaler la fin du jeu. S'il est ramassé, le jeu s'arrête.
- Ajout d'un troisième type d'ennemi : le Boss qui a la capacité de faire apparaitre des BombFoes, des HellSkulls et de lancer des flammes.
- Ajout de deux aires supplémentaires : Sanctum et SanctumEntrance. SanctumEntrance permet de s’équiper pour entrer dans Sanctum, où l’on affronte le boss final.
- (Pour les aires supplémentaires, nous avons aussi effectué des changements aux fichiers images background et behavior qui ne correspondaient pas tout à fait).
- Mourir dans Sanctum (ou ResetArea) nous fait revenir dans SanctumEntrance avec l'inventaire initial.