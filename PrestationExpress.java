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

public class PrestationExpress extends Prestation {
   
    private boolean repassage;
   
    //constructeur
    public PrestationExpress (char categorie, boolean repassage) {
        super (categorie);
        this.repassage = repassage;
    }
   
    //méthode
   
    public double nettoyage(double[][] tabTarifs) {
        double total = lavage(tabTarifs) + sechage(tabTarifs);
        if (repassage) {
            int col = getIndexCategorie();
            total += tabTarifs[3][col];
        }
        return total;
    }
   
    public String toString() {
        return "Prestation express :" + super.toString() + ", Repassage :" + repassage;
    }  
    
    public String versFichier() {
        return super.versFichier() + " : " + repassage;
    }
    
    public double detachage(double[][] tabTarifs) {
        return 0.0;
    }
}
