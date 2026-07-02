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
public class RokPredmetCRUD {
    public void insert(int rokID, int predmetID, Date termin, String oblik, String tip) throws SQLException {
        String sql = "INSERT INTO rok_predmet (rokID, predmetID, termin, oblik, tip) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, rokID);
            ps.setInt(2, predmetID);
            ps.setDate(3, termin);
            ps.setString(4, oblik);
            ps.setString(5, tip);
            ps.executeUpdate();
        }
    }

    public void printAll() throws SQLException {
        String sql = "SELECT * FROM rok_predmet";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Termini ispita (Rok - Predmet) ---");
            while (rs.next()) {
                System.out.println("Rok: " + rs.getInt("rokID") + " | Predmet: " + rs.getInt("predmetID") + 
                                   " | Termin: " + rs.getDate("termin") + " | Tip: " + rs.getString("tip"));
            }
        }
    }

    public void updateTermin(int rokID, int predmetID, Date noviTermin) throws SQLException {
        String sql = "UPDATE rok_predmet SET termin = ? WHERE rokID = ? AND predmetID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setDate(1, noviTermin);
            ps.setInt(2, rokID);
            ps.setInt(3, predmetID);
            ps.executeUpdate();
        }
    }

    public void delete(int rokID, int predmetID) throws SQLException {
        String sql = "DELETE FROM rok_predmet WHERE rokID = ? AND predmetID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, rokID);
            ps.setInt(2, predmetID);
            ps.executeUpdate();
        }
    }
}
