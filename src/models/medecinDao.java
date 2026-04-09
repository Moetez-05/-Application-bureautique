package models;
import java.sql.*;
import Utils.ConnexionDB;
import java.util.ArrayList;
import java.util.List;
public class medecinDao {
	 public void inscription(medecin m) {
	        String req = "INSERT INTO medecin (id_medecin,nom, prenom, specialite, telephone) VALUES (?,?, ?, ?, ?)";
	        try (Connection con = ConnexionDB.getConnection();
	             PreparedStatement stmt = con.prepareStatement(req)) {
	        		stmt.setString(1,m.getIdMedecin());
	            stmt.setString(2,m.getNom());
	            stmt.setString(3,m.getPrenom());
	            stmt.setString(4,m.getSpecialite());
	            stmt.setString(5,m.getTelephone());
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	 public boolean login(String nom, String id) {
		    try (Connection con = ConnexionDB.getConnection()) {
		        String req = "SELECT * FROM medecin WHERE id_medecin = ? AND nom = ?";
		        PreparedStatement ps = con.prepareStatement(req);
		        ps.setString(1, id);   
		        ps.setString(2, nom); 
		        ResultSet rs = ps.executeQuery();
		        return rs.next();
		    } catch (SQLException e) {
		        e.printStackTrace();
		        return false;
		    }
		}

	 }


