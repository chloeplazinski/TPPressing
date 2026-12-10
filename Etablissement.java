package tppressing;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * DUMAS Clara PLAZINSKI Chloé Groupe DB 17/11
 */

public class Etablissement {

    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[] tabDepots;
    private double[][] tabTarifs;
    private static final int MAX_CLIENTS = 100;
    private static final int MAX_DEPOTS = 500;
//constructeur

    public Etablissement(String nom, double[][] tabTarifs) {
        this.nom = nom;
        this.tabTarifs = tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }
//méthode

    public void afficher() {
        System.out.println("Établissement : " + nom);
        System.out.println("Liste des clients ( " + nbreClients + " )");
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(tabClients[i].toString());
        }
        System.out.println("Liste des dépôts ( " + nbreDepots + " )");
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(tabDepots[i].toString());
        }
        System.out.println("Grille des tarifs (A / B / C) ");
        for (int i = 0; i < tabTarifs.length; i++) {
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + " €\t");
            }
            System.out.println();
        }
    }

    public Client ajouter(String nom, String tel) {
        Client newClient = new Client(nom, tel);
        int place = 0;
        while (place < nbreClients && newClient.placerApres(tabClients[place])) {
            place++;
        }
        for (int i = nbreClients; i > place; i--) {
            tabClients[i] = tabClients[i - 1];
        }
        tabClients[place] = newClient;
        nbreClients++;
        return newClient;
    }

    public Client ajouter(String nom, String tel, String email) {
        Client newClient = new Client(nom, tel, email);
        int place = 0;
        while (place < nbreClients && newClient.placerApres(tabClients[place])) {
            place++;
        }
        for (int i = nbreClients; i > place; i--) {
            tabClients[i] = tabClients[i - 1];
        }
        tabClients[place] = newClient;
        nbreClients++;
        return newClient;
    }

    public Client rechercher(String nom, String tel) {
        for (int i = 0; i < nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }

    private double enregistrerDepot(Prestation prest, Client client) {
        if (nbreDepots >= MAX_DEPOTS) {
            return -1;
        }
        double prix = prest.nettoyage(tabTarifs); // calcule le prix total
        LocalDateTime dateDepot = LocalDateTime.now(); // date et heure actuelles
        Depot nouveauDepot = new Depot(nbreDepots + 1, client, prest, prix, dateDepot);
// Recherche de la place pour garder le tableau trié du plus ancien au plus récent
        int place = 0;
        while (place < nbreDepots && !dateDepot.isBefore(tabDepots[place].getDateD())) {
            place++;
        }
// Décalage vers la droite pour faire de la place
        for (int i = nbreDepots; i > place; i--) {
            tabDepots[i] = tabDepots[i - 1];
        }
        tabDepots[place] = nouveauDepot;
        nbreDepots++;
        return prix;
    }

    public double ajouter(Client client, char categorie, boolean repassage) {
        Prestation prest = new PrestationExpress(categorie, repassage); // prestation express
        return enregistrerDepot(prest, client);
    }

    public double ajouter(Client client, char categorie) {
        Prestation prest = new PrestationStandard(categorie); // prestation standard
        return enregistrerDepot(prest, client);
    }

    public double ajouter(Client client, char categorie, int typeTache) {
        Prestation prest = new PrestationIntensive(categorie, typeTache); // prestation intensive
        return enregistrerDepot(prest, client);
    }

public void deposer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Téléphone : ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.print("Nouveau client. Email (laisser vide si aucun) : ");
            String email = sc.nextLine();
            if (email.isEmpty()) {
                client = ajouter(nom, tel);
            } else {
                client = ajouter(nom, tel, email);
            }
        }

        System.out.print("Catégorie du vêtement (A, B ou C) : ");
        char cat = sc.nextLine().toUpperCase().charAt(0);

        System.out.println("Type de prestation : 1 = Express, 2 = Standard, 3 = Intensive");
        int choix = sc.nextInt();
        double prix = 0;

        if (choix == 1) {
            System.out.print("Repassage (true/false) : ");
            boolean repassage = sc.nextBoolean();
            prix = ajouter(client, cat, repassage);
        } else if (choix == 2) {
            prix = ajouter(client, cat);
        } else if (choix == 3) {
            System.out.print("Type de tache (1: sueur, 2: vin, 3: graisse, 4: encre) : ");
            int typeTache = sc.nextInt();
            prix = ajouter(client, cat, typeTache);
        }
        System.out.println("Dépôt enregistré ! Prix à payer : " + prix + " €");
    }

public void retirer() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom du client : ");
        String nom = sc.nextLine();
        System.out.print("Téléphone : ");
        String tel = sc.nextLine();

        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }

        boolean trouve = false;
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getClient() == client && tabDepots[i].getDateR() == null) {
                System.out.println("Récupération de : " + tabDepots[i]);
                tabDepots[i].retirer();
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun vêtement à récupérer pour ce client.");
        }
    }


public void lister(LocalDate dateD) {
        System.out.println("Dépôts effectués le " + dateD + " :");
        for (int i = 0; i < nbreDepots; i++) {
            if (tabDepots[i].getDateD().toLocalDate().equals(dateD)) {
                System.out.println(tabDepots[i]);
            }
        }
    }

    
public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) {
        Client client = rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }
        System.out.println("Dépôts de " + nom + " entre le " + dateDeb + " et le " + dateFin + " :");
        for (int i = 0; i < nbreDepots; i++) {
            LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();
            if (tabDepots[i].getClient() == client && !dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin)) {
                System.out.println(tabDepots[i]);
            }
        }
    }


private static final String FICH_CLIENTS = "fichierClients.txt";

    public void versFichierClients() throws IOException {
        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            fw.write(tabClients[i].versFichier() + "\n");
        }
        fw.close();
    }

    public void depuisFichierClients() throws IOException {
        FileReader fr = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreClients = 0;
        while (ligne != null) {
            String[] infos = ligne.split(":");
            Client cl;
            if (infos.length == 3) {
                cl = new Client(infos[0].trim(), infos[1].trim(), infos[2].trim());
            } else {
                cl = new Client(infos[0].trim(), infos[1].trim());
            }
            tabClients[nbreClients] = cl;
            nbreClients++;
            ligne = br.readLine();
        }
        br.close();
        fr.close();
    }
    
    
    private static final String FICH_DEPOTS = "fichierDepots.txt";

    public void versFichierDepots() throws IOException {
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            fw.write(tabDepots[i].versFichier() + "\n");
        }
        fw.close();
    }

    public void depuisFichierDepots() throws IOException {
        FileReader fr = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fr);
        nbreDepots = 0;
        String lig1 = br.readLine();
        while (lig1 != null) {
            String lig2 = br.readLine();
            String lig3 = br.readLine();

            // Ligne 1 : num : dateD (: dateR)
            String[] info1 = lig1.split(":");
            int num = Integer.parseInt(info1[0].trim());
            LocalDateTime dateD = LocalDateTime.parse(info1[1].trim());
            LocalDateTime dateR = null;
            if (info1.length == 3) {
                dateR = LocalDateTime.parse(info1[2].trim());
            }

            // Ligne 2 : nom : tel
            String[] info2 = lig2.split(":");
            Client client = rechercher(info2[0].trim(), info2[1].trim());

            // Ligne 3 : categorie : (repassage OU typeTache) : prix
            String[] info3 = lig3.split(":");
            char cat = info3[0].trim().charAt(0);
            Prestation prest;
            double prix;
            if (info3.length == 2) {
                prest = new PrestationStandard(cat);
                prix = Double.parseDouble(info3[1].trim());
            } else {
                String milieu = info3[1].trim();
                if (milieu.equals("true") || milieu.equals("false")) {
                    prest = new PrestationExpress(cat, Boolean.parseBoolean(milieu));
                } else {
                    prest = new PrestationIntensive(cat, Integer.parseInt(milieu));
                }
                prix = Double.parseDouble(info3[2].trim());
            }

            tabDepots[nbreDepots] = new Depot(num, client, prest, prix, dateD, dateR);
            nbreDepots++;
            lig1 = br.readLine();
        }
        br.close();
        fr.close();
    }
}