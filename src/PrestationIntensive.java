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

public class PrestationIntensive extends PrestationStandard {
   
    private int typeTache;
    private static final double[] MAJORATIONS = {0.10, 0.20, 0.30, 0.40};
   
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache= typeTache;
    }
   
    private double getMajoration() {
        if (typeTache >= 1 && typeTache <= MAJORATIONS.length) {
            return MAJORATIONS[typeTache - 1];
        }
        return 0.0;
    }
   
    public double lavage(double[][] tabTarifs) {
        return super.lavage(tabTarifs) * (1 + getMajoration());
    }
   
    public double detachage(double[][] tabTarifs) {
        return super.detachage(tabTarifs) * (1 + getMajoration());
    }
   
    public String toString(){
        return "Prestation Intensive, Catégorie : " + super.getCategorie() + ", Type de tache: " + typeTache;
    }
   
    
   public String versFichier() {
        return super.versFichier() + " : " + typeTache;
    }
}
