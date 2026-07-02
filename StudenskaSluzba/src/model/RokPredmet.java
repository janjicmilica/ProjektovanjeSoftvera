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
public class RokPredmet {
    private Rok rok;
    private Predmet predmet;
    private LocalDateTime termin;
    private String oblik;
    private String tip;

    public RokPredmet(Rok rok, Predmet predmet, LocalDateTime termin, String oblik, String tip) {
        this.rok = rok;
        this.predmet = predmet;
        this.termin = termin;
        this.oblik = oblik;
        this.tip = tip;
    }

    public Rok getRok() {
        return rok;
    }

    public void setRok(Rok rok) {
        this.rok = rok;
    }

    public Predmet getPredmet() {
        return predmet;
    }

    public void setPredmet(Predmet predmet) {
        this.predmet = predmet;
    }

    public LocalDateTime getTermin() {
        return termin;
    }

    public void setTermin(LocalDateTime termin) {
        this.termin = termin;
    }

    public String getOblik() {
        return oblik;
    }

    public void setOblik(String oblik) {
        this.oblik = oblik;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    @Override
    public String toString() {
        return "RokPredmet{" + "rok=" + rok + ", predmet=" + predmet + ", termin=" + termin + ", oblik=" + oblik + ", tip=" + tip + '}';
    }
    
    
}
