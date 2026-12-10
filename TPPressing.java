/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * DUMAS Clara 
 * PLAZINSKI Chloé 
 * Groupe DB 
 * 17/11
 */

/* public class TPPressing {

    public static void main(String[] args) throws IOException {
        PrestationStandard ps1 = new PrestationStandard('A');
        System.out.println(ps1);
        PrestationIntensive pi1 = new PrestationIntensive('B', 4);
        System.out.println(pi1);
        
        Client client1 = new Client("Chloé", "6");
        System.out.println(client1);
        
        Client client2 = new Client("Chloé", "7");
        System.out.println(client2);
        
        if (client2.placerApres(client1)) {
            System.out.println("vrai");
        } else {
            System.out.println("faux");
        }
        
        Depot d1 = new Depot(7, client1, ps1, 15.50, LocalDateTime.now());
        System.out.println(d1);
        
        double[][] tabTarifs = {{8, 12, 14}, {4, 4.2, 4.4}, {3, 4.5, 5.25}, {5, 5, 8}};
        Etablissement etab = new Etablissement("C&C", tabTarifs);
        etab.depuisFichierClients();
//menu
        etab.afficher();
//etab.ajouter("Chloe","066710");
//etab.ajouter("Clara","0610", "clacla.sdum@gmail.com");
        etab.versFichierClients();
    

etab.deposer();
etab.retirer();
    }
} */


public class TPPressing {

    public static void main(String[] args) throws IOException {
        double[][] tabTarifs = {{8, 12, 14}, {4.2, 4, 4.4}, {4.5, 3, 5.25}, {5, 5, 8}};
        Etablissement etab = new Etablissement("C&C", tabTarifs);

        new java.io.File("fichierClients.txt").createNewFile();
        new java.io.File("fichierDepots.txt").createNewFile();

// Chargement des fichiers texte
        etab.depuisFichierClients();
        etab.depuisFichierDepots();

        
        // Menu
        Scanner sc = new Scanner(System.in);
        int choix = -1;
        while (choix != 0) {
            System.out.println("\n MENU PRESSING C&C ");
            System.out.println("1. Afficher l'établissement (clients, dépôts, tarifs)");
            System.out.println("2. Enregistrer un dépôt de vêtement");
            System.out.println("3. Enregistrer un retrait de vêtement");
            System.out.println("4. Lister les dépôts d'une date donnée");
            System.out.println("5. Lister les dépôts d'un client entre deux dates");
            System.out.println("0. Quitter et sauvegarder");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    etab.afficher();
                    break;
                case 2:
                    etab.deposer();
                    break;
                case 3:
                    etab.retirer();
                    break;
                case 4:
                    System.out.print("Date recherchée (format AAAA-MM-JJ) : ");
                    LocalDate date = LocalDate.parse(sc.nextLine());
                    etab.lister(date);
                    break;
                case 5:
                    System.out.print("Nom du client : ");
                    String nom = sc.nextLine();
                    System.out.print("Téléphone du client : ");
                    String tel = sc.nextLine();
                    System.out.print("Date de début (format AAAA-MM-JJ) : ");
                    LocalDate dateDeb = LocalDate.parse(sc.nextLine());
                    System.out.print("Date de fin (format AAAA-MM-JJ) : ");
                    LocalDate dateFin = LocalDate.parse(sc.nextLine());
                    etab.lister(nom, tel, dateDeb, dateFin);
                    break;
                case 0:
                    System.out.println("Sauvegarde en cours...");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }

        // Création des fichiers
new java.io.File("fichierClients.txt").createNewFile();
new java.io.File("fichierDepots.txt").createNewFile();

// Chargement des fichiers texte
etab.depuisFichierClients();
etab.depuisFichierDepots();


        // Sauvegarde dans les fichiers texte
        etab.versFichierClients();
        etab.versFichierDepots();
        System.out.println("Données sauvegardées. Au revoir !");
    }
}