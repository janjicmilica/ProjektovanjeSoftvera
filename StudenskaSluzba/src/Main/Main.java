/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import upiti.NastavnikCRUD;
import upiti.PredmetCRUD;

/**
 *
 * @author Damjan
 */
public class Main {
    public static void main(String[] args) {
        NastavnikCRUD nc = new NastavnikCRUD();
        PredmetCRUD pc = new PredmetCRUD();
        
        try {
            nc.printNastavniciZaPredmet(1);
            
            pc.printPredmetiURoku(1);
            
            pc.printPredmetiZaNastavnika(2);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
