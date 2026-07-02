/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package upiti;

import konekcija.DBConnection;
import java.sql.*;
/**
 *
 * @author Damjan
 */
public class NastavnikPredmetCRUD {
    public void insert(int nastavnikID, int predmetID, String tip, String oblikPredavanja) throws SQLException {
        String sql = "INSERT INTO nastavnik_predmet (nastavnikID, predmetID, tip, oblikPredavanja) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, nastavnikID);
            ps.setInt(2, predmetID);
            ps.setString(3, tip);
            ps.setString(4, oblikPredavanja);
            ps.executeUpdate();
        }
    }

    public void printAll() throws SQLException {
        String sql = "SELECT * FROM nastavnik_predmet";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Nastavnici i Predmeti ---");
            while (rs.next()) {
                System.out.println("Nastavnik: " + rs.getInt("nastavnikID") + " | Predmet: " + rs.getInt("predmetID") + 
                                   " | Tip: " + rs.getString("tip") + " | Oblik: " + rs.getString("oblikPredavanja"));
            }
        }
    }

    // UPDATE zahteva OBA ID-ja da bi nasao tacan red!
    public void update(int nastavnikID, int predmetID, String noviTip, String noviOblik) throws SQLException {
        String sql = "UPDATE nastavnik_predmet SET tip = ?, oblikPredavanja = ? WHERE nastavnikID = ? AND predmetID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, noviTip);
            ps.setString(2, noviOblik);
            ps.setInt(3, nastavnikID);
            ps.setInt(4, predmetID);
            ps.executeUpdate();
        }
    }

    public void delete(int nastavnikID, int predmetID) throws SQLException {
        String sql = "DELETE FROM nastavnik_predmet WHERE nastavnikID = ? AND predmetID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, nastavnikID);
            ps.setInt(2, predmetID);
            ps.executeUpdate();
        }
    }
}
