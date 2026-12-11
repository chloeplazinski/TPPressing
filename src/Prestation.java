package tppressing;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * DUMAS Clara
 * PLAZINSKI Chloé
 * Groupe DB
 * 17/11
 */

public abstract class Prestation {

    private char categorie;

    //constructeur
    public Prestation(char categorie) {
        this.categorie = categorie;
    }
//méthodes

    // non abstraite : la conversion de la catégorie ('A', 'B', 'C') en indice de colonne est identique pour toutes les prestations
    protected int getIndexCategorie() {
        switch (categorie) {
            case 'A':
                return 0;
            case 'B':
                return 1;
            case 'C':
                return 2;
            default:
                return -1;
        }
    }

    // non abstraite : le calcul de base du lavage est commun à toutes les prestations (PrestationIntensive est la seule qui le redéfinit)
    public double lavage(double[][] tabTarifs) {
        int col = getIndexCategorie();
        return tabTarifs[0][col];
    }

    // non abstraite : le tarif du séchage se calcule de la même manière pour toutes les prestations
    public double sechage(double[][] tabTarifs) {
        int col = getIndexCategorie();
        return tabTarifs[1][col];
    }

    // abstraite : le détachage n'existe pas dans PrestationExpress (0 €) alors qu'il est facturé dans PrestationStandard et majoré dans PrestationIntensive : il n'a donc pas de comportement commun par défaut
    public abstract double detachage(double[][] tabTarifs);

    // non abstraite : la formule de base (lavage + séchage + détachage) est commune et s'appuie sur le polymorphisme (redéfini dans Express et Standard pour gérer le repassage)
    public double nettoyage(double[][] tabTarifs) {
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs);
    }

    // non abstraite : l'affichage de la catégorie est identique pour toutes les sous-classes qui la réutilisent avec super.toString()
    public String toString() {
        return "" + categorie;
    }

    // non abstraite : l'accesseur de l'attribut privé categorie est commun à toutes les sous-classes
    public char getCategorie() {
        return categorie;
    }
    
    // non abstraite : le format de base pour l'écriture dans le fichier texte (la catégorie) est identique pour toutes les prestations
    public String versFichier() {
        return "" + categorie;
    }
}