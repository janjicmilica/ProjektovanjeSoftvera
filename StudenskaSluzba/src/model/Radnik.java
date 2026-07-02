/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Damjan
 */
public class Radnik {
    private int radnikID;
    private String ime;
    private String prezime;

    public Radnik(int radnikID, String ime, String prezime) {
        this.radnikID = radnikID;
        this.ime = ime;
        this.prezime = prezime;
    }

    public int getRadnikID() {
        return radnikID;
    }

    public void setRadnikID(int radnikID) {
        this.radnikID = radnikID;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    @Override
    public String toString() {
        return "Radnik{" + "radnikID=" + radnikID + ", ime=" + ime + ", prezime=" + prezime + '}';
    }
    
    
}
