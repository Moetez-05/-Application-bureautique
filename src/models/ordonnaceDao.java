package models;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Utils.ConnexionDB;

public class ordonnaceDao {
    public void ajouterOrdonnance(ordonnance o) {
        String req = "INSERT INTO ordonnance (id_ordonnance, id_patient, date_creation, contenu) VALUES (?,?,?,?)";
        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(req)) {
            
            stmt.setString(1, o.getIdOrdonnace());
            stmt.setString(2, o.getIdPatient());
            
            stmt.setString(3, o.getDateCreation());
            stmt.setString(4, o.getContenu());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void supprimerOrdonnance(String idOrdonnance) {
        String sql = "DELETE FROM ordonnance WHERE id_ordonnance=?";
        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, idOrdonnance);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<ordonnance> listerOrdonnances(String idOrdonnance) {
        List<ordonnance> liste = new ArrayList<>();
        String sql = "SELECT * FROM ordonnance WHERE id_ordonnance = ?";

        try (Connection con = ConnexionDB.getConnection(); 
             PreparedStatement stmt = con.prepareStatement(sql)) { 

            stmt.setString(1, idOrdonnance);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ordonnance o = new ordonnance(rs.getString("id_ordonnance"),rs.getString("id_patient"),rs.getString("date_creation"),rs.getString("contenu"));
                liste.add(o);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
    public List<ordonnance> listerToutesOrdonnances() {
        List<ordonnance> liste = new ArrayList<>();
        String sql = "SELECT * FROM ordonnance";
        
        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
             
            while (rs.next()) {
                ordonnance o = new ordonnance(rs.getString("id_ordonnance"),rs.getString("id_patient"),rs.getString("date_creation"),rs.getString("contenu"));
                liste.add(o);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

}
