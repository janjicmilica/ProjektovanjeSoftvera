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
public class NastavnikCRUD {
    public void insert(String ime, String prezime, int zvanjeID) throws SQLException {
        String sql = "INSERT INTO nastavnik (ime, prezime, zvanjeID) VALUES (?, ?, ?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, ime);
            ps.setString(2, prezime);
            ps.setInt(3, zvanjeID);
            ps.executeUpdate();
            System.out.println("Uspesno dodat nastavnik.");
        }
    }

    public void printAll() throws SQLException {
        String sql = "SELECT * FROM nastavnik";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Lista nastavnika ---");
            while (rs.next()) {
                System.out.println(rs.getInt("nastavnikID") + ". " + 
                                   rs.getString("ime") + " " + 
                                   rs.getString("prezime") + " (Zvanje ID: " + 
                                   rs.getInt("zvanjeID") + ")");
            }
        }
    }
    
    public void printNastavniciZaPredmet(int predmetID) throws SQLException {
        String sql = "SELECT n.nastavnikID, n.ime, n.prezime " +
                     "FROM nastavnik n " +
                     "JOIN nastavnik_predmet np ON n.nastavnikID = np.nastavnikID " +
                     "WHERE np.predmetID = ?";

        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, predmetID);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n--- Profesori na predmetu (ID: " + predmetID + ") ---");
                boolean imaPodataka = false;
                while (rs.next()) {
                    imaPodataka = true;
                    System.out.println(rs.getInt("nastavnikID") + ". " + 
                                       rs.getString("ime") + " " + rs.getString("prezime"));
                }
                if (!imaPodataka) {
                    System.out.println("Na ovom predmetu trenutno nema angazovanih profesora.");
                }
            }
        }
    }

    public void update(int id, String novoIme, String novoPrezime) throws SQLException {
        String sql = "UPDATE nastavnik SET ime = ?, prezime = ? WHERE nastavnikID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, novoIme);
            ps.setString(2, novoPrezime);
            ps.setInt(3, id);
            ps.executeUpdate();
            System.out.println("Podaci o nastavniku azurirani.");
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM nastavnik WHERE nastavnikID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Nastavnik obrisan.");
        }
    }
}
