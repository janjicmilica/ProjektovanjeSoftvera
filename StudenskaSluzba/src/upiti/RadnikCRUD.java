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
public class RadnikCRUD {
    public void insert(String ime, String prezime) throws SQLException {
        String sql = "INSERT INTO radnik (ime, prezime) VALUES (?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, ime);
            ps.setString(2, prezime);
            ps.executeUpdate();
        }
    }

    public void printAll() throws SQLException {
        String sql = "SELECT * FROM radnik";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Radnici u Studentskoj Sluzbi ---");
            while (rs.next()) {
                System.out.println(rs.getInt("radnikID") + ". " + rs.getString("ime") + " " + rs.getString("prezime"));
            }
        }
    }
    public void update(int id, String novoIme, String novoPrezime) throws SQLException {
        String sql = "UPDATE radnik SET ime = ?, prezime = ? WHERE radnikID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, novoIme);
            ps.setString(2, novoPrezime);
            ps.setInt(3, id);
            ps.executeUpdate();
            System.out.println("Podaci o radniku azurirani.");
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM radnik WHERE radnikID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Radnik obrisan.");
        }
    }
}
