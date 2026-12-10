package tppressing;


import tppressing.Client;
import java.time.LocalDateTime;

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

public class Depot {

    private int num;
    private Client client;
    private Prestation prest;
    private double prix;
    private LocalDateTime dateD;
    private LocalDateTime dateR;

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }

    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD, LocalDateTime dateR) {
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
        this.dateR = dateR;
    }

    public void retirer() {
        this.dateR = LocalDateTime.now();
    }

    public LocalDateTime getDateD() {
        return dateD;
    }

    public Client getClient() {
        return client;
    }

    public LocalDateTime getDateR() {
        return dateR;
    }

    public String toString() {
        String res = "Dépôt n°" + num + ", Date de dépôt : " + dateD + ", Prix : " + prix + "€\n"
                   + "Client : " + client.toString() + "\n"
                   + "Prestation : " + prest.toString();
        if (dateR != null) {
            res += "\nDate de retrait : " + dateR;
        }
        return res;
    }

    public String versFichier() {
        String lig1 = num + " : " + dateD;
        if (dateR != null) {
            lig1 += " : " + dateR;
        }
        String lig2 = client.getNom() + " : " + client.getTel();
        String lig3 = prest.versFichier() + " : " + prix;
        return lig1 + "\n" + lig2 + "\n" + lig3;
    }
}