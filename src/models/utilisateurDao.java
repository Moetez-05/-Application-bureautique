package models;
import java.sql.*;
import Utils.ConnexionDB;
public class utilisateurDao {
    	public boolean loginUtilisateur(utilisateur e) {
    	        String req = "SELECT * FROM utilisateur WHERE nomUtilisateur = ? AND cin = ?";
    	        try (Connection con = ConnexionDB.getConnection()) {
    	            PreparedStatement stmt = con.prepareStatement(req);
    	            stmt.setString(1, e.getNomUtilisateur());
    	            stmt.setString(2, e.getCin());
    	            ResultSet rs = stmt.executeQuery();
    	            return rs.next();
    	        } catch (SQLException ex) {
    	            ex.printStackTrace();
    	            return false;
    	        }
    	    }
   }


