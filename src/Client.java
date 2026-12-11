package tppressing;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 * DUMAS Clara PLAZINSKI Chloé Groupe DB 17/11
 */
public class Client {

    public String nom;
    public String tel;
    public String email;
//constructeur qui permet de créer un client en donnant un nom et un numéro de téléphone

    public Client(String nom, String tel) {
        this.nom = nom;
        this.tel = tel;
        this.email = null;
    }
//constructeur qui permet de créer un client en donnant en plus une adresse électronique, lorsqu’elle est renseignée

    public Client(String nom, String tel, String email) {
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
//méthodes

    public String toString() {
        if (email != null) {
            return nom + " : " + tel + " : " + email;
        } else {
            return nom + " : " + tel;
        }
    }

    public boolean placerApres(Client autreclient) {
        int ComparerNom = this.nom.compareTo(autreclient.nom);
        int ComparerTel = this.tel.compareTo(autreclient.tel);
        if (ComparerNom > 0) {
            return true;
        } else if (ComparerNom == 0) {
            /*if (ComparerTel > 0) {
                return true;
            } else {
                return false;
            }*/
            return (ComparerTel > 0);
        } else {
            return false;
        }
    }

    public String getNom() {
        return nom;
    }

    public String getTel() {
        return tel;
    }

    public String versFichier() {
        if (email != null) {
            return nom + " : " + tel + " : " + email;
        } else {
            return nom + " : " + tel;
        }
    }
}