## Bienvenue sur le projet logiciel INF353

Cette page est une ébauche de fichier README pour présenter le projet logiciel INF3 du groupe.

Vos enseignants vous demandent d'utiliser cette page pour tenir le journal de groupe de votre activité de développement logiciel. 
Un journal doit être tenu **au fur et à mesure** de l'avancement du travail. Il doit comporter a minima :

* les tâches envisagées lors de chaques séances, 
* la répartition des tâches entre les membres du groupe, 
* les difficultés rencontrées lors de l'avancement du projet,
* les modalités mises en oeuvre au sein du groupe pour résoudre les difficultés

Ne vous censurez pas, vous ne serez pas évalués sur vos difficultés, mais plutôt sur votre capacité à avoir consciences de ces difficultés et votre initiative pour mettre en oeuvre des solutions. Un groupe qui n'a pas de difficultés, cela n'existe pas, cela veut juste dire qu'il n'a pas forcément conscience des difficultés auquel il fait face.

La suite est un exemple de mise en forme, pour vous donner des éléments pour rédiger votre journal en [langage MarkDown](https://github.com/adam-p/markdown-here/wiki/Markdown-Cheatsheet).

## Semaine du 4/11
Création du gitlab, configuration. 


## Semaine du 11/11
1. Création de la matrice d'indexage des documents, utilisant:
* Un lecteur de document naïf
* Un dictionnaire naïf et un dictionnaire d'occurrences
* Une représentation de la matrice et une représentation de la requête
2. Calcul du produit scalaire
3. Premiers tests à partir de la classe Main

    # A faire
    1. Résoudre le problème lié aux accents et autres caractères "spéciaux" dans le dictionnaire
    2. Implémenter la classe Correspondance qui renvoie les documents par ordre de pertinence
    3. Créer des classes de tests 
    4. Rendre la matrice "dynamique" pour optimiser les calculs (résolu avec la matrice et le dictionnaire creux)
    5. ... ?

    # Classe RepresentationMatrice :
    - [x] Constructeur
    - [ ] Parcours des documents et construction du Dico
    - [ ] Remplir la matrice
    - [ ] Ajouter nombre d'occurences


## Semaine du 18/11
* Ajout de la classe Utils
* Ajout de la classe correspondance (n'existe plus)
* Faire en sorte que le lecteur prenne en compte les caractères spéciaux
* Ajout du répertoire Tests


## Semaine du 02/12
* Implémentation des nouvelles classes introduites par le prof
* Mise à jour des autres classes


## Semaine du 09/12
* Création de la classe Formatage
* Ajout de la méthode affecte à la classe Cellule 
* Ajout d'un deuxième constructeur à la classe MatriceCreuse qui lit une matrice sauvée dans un fichier
* Ajout du dicotionnaire de stopwords


## Semaine bloquée 
* Rassemblement des classes de pondération et création des matrices.
* Gestion des erreurs
* Extention de la requete avec les synonymes.
* Création d'une matrice + requete avec tree-tagger 
* Implémentation d'une nouvelle stoplist 

    # Problèmes rencontrés
    * Normalisation consinus (résolu en utilisant des doubles)
    * Problème avec le tri (résolu avec le tri fusion)
    * Toutes les requetes sauf une (la première) ont un score nul avec trec_eval (pas encore résolu) 






## Formatage du texte
Vous pouvez utiliser :
1. des listes numérotées, 
    * des sous listes
    * avec différents points
1. le numéro étant géré par MarkDown
2. il suffit que ça commence par un chiffre...

Cheat Sheet du [langage MarkDown]:
(https://github.com/adam-p/markdown-here/wiki/Markdown-Cheatsheet)

-------

Bon projet logiciel 
