package tppressing;


import tppressing.Prestation;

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

public class PrestationStandard extends Prestation {
   
    public PrestationStandard( char categorie){
        super(categorie);
    }
   
    public double detachage(double[][] tabTarifs) {
        int col = getIndexCategorie();
        return tabTarifs[2][col];
    }

    public double nettoyage(double[][] tabTarifs) {
        int col = getIndexCategorie();
        return super.nettoyage(tabTarifs) + tabTarifs[3][col]; // + repassage toujours inclus
    }
   
    public String toString(){
        return "Prestation Standard, Catégorie : " + super.getCategorie();
    }
}
