/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Damjan
 */
public class Zvanje {
    private int zvanjeID;
    private String naziv;

    // Konstruktori, Getteri i Setteri
    public Zvanje(int zvanjeID, String naziv) {
        this.zvanjeID = zvanjeID;
        this.naziv = naziv;
    }

    public int getZvanjeID() {
        return zvanjeID;
    }

    public void setZvanjeID(int zvanjeID) {
        this.zvanjeID = zvanjeID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String toString() {
        return "Zvanje{" + "zvanjeID=" + zvanjeID + ", naziv=" + naziv + '}';
    }
    
    
}
