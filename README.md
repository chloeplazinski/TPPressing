# TPPressing

Projet Java de gestion d'un pressing (TP de CPO).
L'application fonctionne en console et permet de gérer les clients, les dépôts de vêtements, le calcul des tarifs selon la prestation et la sauvegarde des données.

## Organisation des fichiers

* `src/` :
  * `Client.java` : infos d'un client et comparaison pour le tri alphabétique.
  * `Prestation.java` : classe abstraite de base pour les prestations.
  * `PrestationExpress.java`, `PrestationStandard.java`, `PrestationIntensive.java` : les trois formules avec leurs règles de tarif et de majoration.
  * `Depot.java` : suivi d'un dépôt (client, prestation, prix, dates de dépôt et de retrait).
  * `Etablissement.java` : gestion des listes de clients/dépôts, des tarifs et lecture/écriture dans les fichiers.
  * `TPPressing.java` : classe principale avec le menu console.
* `fichierClients` et `fichierDepots` : fichiers texte de sauvegarde.

## Comment lancer le programme

Sous NetBeans, ouvrir le projet et exécuter `TPPressing.java`.

Depuis un terminal à la racine du dépôt :
```bash
javac src/*.java
java -cp src TPPressing
