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
public class PredmetCRUD {
    public void insert(String naziv) throws SQLException {
        String sql = "INSERT INTO predmet (naziv) VALUES (?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, naziv);
            ps.executeUpdate();
        }
    }

    public void printAll() throws SQLException {
        String sql = "SELECT * FROM predmet";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Predmeti ---");
            while (rs.next()) {
                System.out.println(rs.getInt("predmetID") + ". " + rs.getString("naziv"));
            }
        }
    }
    
    public void printPredmetiZaNastavnika(int nastavnikID) throws SQLException {
        String sql = "SELECT p.predmetID, p.naziv " +
                     "FROM predmet p " +
                     "JOIN nastavnik_predmet np ON p.predmetID = np.predmetID " +
                     "WHERE np.nastavnikID = ?";

        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, nastavnikID);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n--- Predmeti koje drzi profesor (ID: " + nastavnikID + ") ---");
                boolean imaPodataka = false;
                while (rs.next()) {
                    imaPodataka = true;
                    System.out.println(rs.getInt("predmetID") + ". " + rs.getString("naziv"));
                }
                if (!imaPodataka) {
                    System.out.println("Ovaj nastavnik trenutno ne drzi nijedan predmet.");
                }
            }
        }
    }
    
    public void printPredmetiURoku(int rokID) throws SQLException {
        String sql = "SELECT p.predmetID, p.naziv, rp.termin, rp.oblik " +
                     "FROM predmet p " +
                     "JOIN rok_predmet rp ON p.predmetID = rp.predmetID " +
                     "WHERE rp.rokID = ?";

        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, rokID);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n--- Ispiti u roku (ID: " + rokID + ") ---");
                boolean imaPodataka = false;
                while (rs.next()) {
                    imaPodataka = true;
                    System.out.println("Predmet: " + rs.getString("naziv") + 
                                       " | Datum: " + rs.getDate("termin") + 
                                       " | Oblik: " + rs.getString("oblik"));
                }
                if (!imaPodataka) {
                    System.out.println("U ovom roku trenutno nema zakazanih ispita.");
                }
            }
        }
    }

    public void update(int id, String noviNaziv) throws SQLException {
        String sql = "UPDATE predmet SET naziv = ? WHERE predmetID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, noviNaziv);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM predmet WHERE predmetID = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
