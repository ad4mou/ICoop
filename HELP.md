# Description du jeu

## ICoop

Jeu inspiré du jeu Fireboy and Watergirl (https://en.wikipedia.org/wiki/Fireboy_and_Watergirl) et plus généralement du genre de jeu de Coopération.

## But du jeu
Le but du jeu est premièrement d'ouvrir la porte du Manoir. Pour ce faire, il faut récupérer les orbes de OrbWay, les batons dans l'aire Maze et les clés de l'arène.
Une fois la porte ouverte, le but est d'aller dans la salle du Boss et de le vaincre pour récupérer le diamant.

## Lancement du jeu

Le programme principal Ã  lancer est `ch.epfl.cs107.Play`

## Contrôles
- Déplacer les personnages : ROUGE : **WASD**  / BLEU de manière analogue **IJKL**
- Attaquer/Utiliser n'importe quel item = ROUGE : **E**,  BLEU : **O**
- Changer d'équipement: ROUGE : **Q**, BLEU : **U**
- Mettre le jeu en pause: **ESC**
- Réinitialiser l'aire: **T**
- Réinitialiser le jeu: **R**
- Mettre le jeu en pause : **ESC**

## Utilisation des Objets dans l'Inventaires:
En haut à droite est affiché l'objet courant du joueur ROUGE et en haut à gauche celui du BLEU.
les joueurs commencent avec 1 Epée et 1 Bombe.

Pour utiliser les objets :
L'épée: E pour attaquer.
La bombe: appuyer sur E pour poser une bombe devant le joueur, marcher dessus pour la ramasser et appuyer sur E en face d'une bombe l'active. Aussi, la quantité de bombes est limitées. L'explosion d'une bombe peut détruire les murs, rochers et faire des dégâts.
Le baton élémentaire: appuyer sur E pour lancer un projectile élémentaire qui fait des dégâts aux ennemis(pas tous) et détruit les rochers.
L'orbe: Appuyer sur E pour l'utiliser( la barre de vie change alors de couleur pendant toute la durée d'activation) ce qui permet de résister à l'élément de l'orbe pendant 10 secondes.

##  Solution

le Jeu contient 6 Aires Ayant chacune leurs enjeux.

1.Aire Spawn :
C'est dans cette aire que démarre le jeu, on peut s'y entrainer, apprendre à utiliser l'épée et les explosif.
Il faut ensuite aller en haut à droite pour accéder à l'aire OrbWay afin de récupérer les Orbes.

2.Aire OrbWay :
Dans cette aire, l'objectif est de récupérer les Orbes qui permettent de résister aux dégâts liés à l'élément du personnage( dégâts de feu pour le ROUGE, dégâts d'eau pour le BLEU).
Il y a des cette aires des coeurs qui, lorsqu'on leur marche dessus, nous font gagner un point de vie.
Il y a aussi des murs élémentaires qui font des dégâts au joueur du même élément et bloque le joueur de l'élément opposé.
Des plaques de pression permettent de désactiver les murs lorsqu'on leur marche dessus. On peut aussi exploser un mur avec une bombe
On peut revenir dans l'aire Spawn en rebroussant chemin.

3.Aire Maze :
On accède à cette aire par le chemin en bas de Spawn. L'objectif est de récupérer les bâtons élémentaires et d'accéder à l'aire Arena dont l'entrée est tout au bout du chemin, derrière des rochers.
Il y a des ennemis dans cette aire. le premier est le Crane lanceur de feu que l'on peut éliminer avec l'épée ou le baton d'eau.
Le deuxième, plus coriace, est l'Artificier qui ne peut être vaincu que par l'épée et qui s'il voit un jouer, le pourchasse pour lui balancer une bombe.
Une fois, les batons récupérés, on peut les utiliser pour détruire les rochers et accéder à Arena.

4.Aire Arena :
Dans cette aire, l'objectif est de récupérer les deux clés élémentaires et une fois que c'est fait, de prendre le portail pour revenir à l'aire Spawn.
On peut utiliser les batons pour se créer un chemin.

5.Aire SanctumEntrance :
On peut accéder à cette aire par la porte du Manoir. Celle-ci ne sera ouverte que si les orbes, les batons et les clés ont été collectés.
Une fois arrivé dans cette aires, l'objectif est de se préparer au combat final contre le Boss. On peut y récupérer de la vie avec les coeurs et ouvrir les coffres pour obtenir 3 orbes et 5 bombes (si l'on est déjà mort face au Boss, on pourra aussi y récupérer les batons)
Enfin, on accède à la dernière aire par la grande Porte du Sanctuaire.

6.Aire Sanctum :
Dans cette aire, l'objectif est de vaincre le Boss, et de récupérer son diamant (c'est ainsi que l'on gagne le jeu).
Le Boss est invulnérable au feu. Il a la capacité de faire apparaitre des Artificiers s'il voit un joueur. De plus, s'il est attaqué à l'épée, il lance une flamme sur le joueur.
Le Boss a beaucoup de vie, et s'il atteint la moitié de sa vie, il fera apparaitre 4 Cranes lanceurs de feu, 3 Artificiers et va se régénérer. Il peut utiliser cette capacité 3 fois.
Pour le vaincre, il faut éliminer au fur et à mesure les Artificer et les Cranes lanceurs de feu, utiliser des Orbes de Feu pour l'attaquer à l'épée et le baton d'eau à distance.


Conseils pour vaincre le Boss(Ne lire que si vous n'arrivez pas à gagner le jeu) :

Le Boss est très dur à vaincre, surtout si l'on joue seul. Voici la meilleure stratégie :

- Toujours éliminer en priorité les Cranes Lanceurs de feu
- Ignorer le plus possible les Artificiers et ne les éliminer que lorsqu'ils sont nombreux après que le Boss ait utilisé sa capacité spéciale.
- Utiliser les Orbes Rouges pour attaquer un maximum le Boss à l'épée.
- Utiliser le Baton Bleu pour attaquer le Boss(Celui ne peut pas se défendre contre cette arme).
- Si le boss vous regarde, il sera immobilisé le tps qu'il puisse faire apparaitre un Artificier. Vous pouvez utiliser cela à votre avantage.
- Pensez à bien garder l'orbe obtenu dans OrbWay et à récupérer celles du coffres afin d'en avoir le plus possible.