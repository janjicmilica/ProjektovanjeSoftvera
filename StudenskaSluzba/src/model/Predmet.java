/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Damjan
 */
public class Predmet {
    private int predmetID;
    private String naziv;

    public Predmet(int predmetID, String naziv) {
        this.predmetID = predmetID;
        this.naziv = naziv;
    }

    public int getPredmetID() {
        return predmetID;
    }

    public void setPredmetID(int predmetID) {
        this.predmetID = predmetID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    @Override
    public String toString() {
        return "Predmet{" + "predmetID=" + predmetID + ", naziv=" + naziv + '}';
    }
    
    
}
