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
public class ZvanjeCRUD {
    public void printAll() throws SQLException {
        String sql = "SELECT * FROM zvanje";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n--- Zvanja ---");
            while (rs.next()) {
                System.out.println(rs.getInt("zvanjeID") + ". " + rs.getString("naziv"));
            }
        }
    }
}
