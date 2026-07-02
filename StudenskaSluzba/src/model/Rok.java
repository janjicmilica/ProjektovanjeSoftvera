/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author Damjan
 */
public class Rok {
    private int rokID;
    private LocalDateTime datumOd;
    private LocalDateTime datumDo;
    private Radnik radnik; 

    public Rok(int rokID, LocalDateTime datumOd, LocalDateTime datumDo, Radnik radnik) {
        this.rokID = rokID;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.radnik = radnik;
    }

    public int getRokID() {
        return rokID;
    }

    public void setRokID(int rokID) {
        this.rokID = rokID;
    }

    public LocalDateTime getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(LocalDateTime datumOd) {
        this.datumOd = datumOd;
    }

    public LocalDateTime getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(LocalDateTime datumDo) {
        this.datumDo = datumDo;
    }

    public Radnik getRadnik() {
        return radnik;
    }

    public void setRadnik(Radnik radnik) {
        this.radnik = radnik;
    }

    @Override
    public String toString() {
        return "Rok{" + "rokID=" + rokID + ", datumOd=" + datumOd + ", datumDo=" + datumDo + ", radnik=" + radnik + '}';
    }
    
    
}
