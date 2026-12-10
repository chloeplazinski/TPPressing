\# TPPressing — Gestion d'un pressing



Projet de \*\*Conception et Programmation Objet\*\* (2ème année — EPF) développé en Java en mode console.



\## Objectif du projet



Application permettant de gérer l'activité quotidienne d'un pressing :

\* \*\*Gestion de la clientèle :\*\* ajout, recherche et classement lexicographique des clients (nom, téléphone, adresse électronique).

\* \*\*Gestion des dépôts et retraits :\*\* enregistrement horodaté des vêtements déposés (`LocalDateTime`), suivi des récupérations et consultation de l'historique par date ou par client.

\* \*\*Calcul automatisé des tarifs :\*\* calcul du prix selon la catégorie du vêtement (\*\*A\*\* : léger, \*\*B\*\* : poids moyen, \*\*C\*\* : lourd) et le type de prestation choisi.

\* \*\*Persistance des données :\*\* chargement et sauvegarde automatique des clients et des dépôts dans des fichiers texte structurés.



\## Architecture des classes



\* `Client` : modélise un client et gère le tri lexicographique (`placerApres`).

\* `Prestation` \*(classe abstraite)\* : définit la structure générale d'un traitement et le calcul de base des phases (lavage, séchage, détachage).

&#x20; \* `PrestationExpress` : lavage, séchage et repassage en option (sans détachage).

&#x20; \* `PrestationStandard` : détachage, lavage, séchage et repassage inclus.

&#x20;   \* `PrestationIntensive` : hérite de `PrestationStandard` avec application d'une majoration sur le détachage et le lavage selon le type de tache (sueur, vin, graisse, encre).

\* `Depot` : associe un numéro, un client, une prestation, un prix, ainsi que les dates de dépôt et de retrait.

\* `Etablissement` : centralise la grille tarifaire, les tableaux de clients et de dépôts, ainsi que les entrées/sorties fichiers.

\* `TPPressing` : classe principale contenant le menu interactif en console.



\## Exécution



1\. Compiler les fichiers sources Java (`javac \*.java`).

2\. Lancer la classe principale `TPPressing` (`java TPPressing`).

