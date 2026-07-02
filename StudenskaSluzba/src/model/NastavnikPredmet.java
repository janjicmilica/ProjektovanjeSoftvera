/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Damjan
 */
public class NastavnikPredmet {
    private Nastavnik nastavnik;
    private Predmet predmet;
    private String tip;
    private String oblikPredavanja;

    public NastavnikPredmet(Nastavnik nastavnik, Predmet predmet, String tip, String oblikPredavanja) {
        this.nastavnik = nastavnik;
        this.predmet = predmet;
        this.tip = tip;
        this.oblikPredavanja = oblikPredavanja;
    }

    public Nastavnik getNastavnik() {
        return nastavnik;
    }

    public void setNastavnik(Nastavnik nastavnik) {
        this.nastavnik = nastavnik;
    }

    public Predmet getPredmet() {
        return predmet;
    }

    public void setPredmet(Predmet predmet) {
        this.predmet = predmet;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getOblikPredavanja() {
        return oblikPredavanja;
    }

    public void setOblikPredavanja(String oblikPredavanja) {
        this.oblikPredavanja = oblikPredavanja;
    }

    @Override
    public String toString() {
        return "NastavnikPredmet{" + "nastavnik=" + nastavnik + ", predmet=" + predmet + ", tip=" + tip + ", oblikPredavanja=" + oblikPredavanja + '}';
    }
    
    
}
