package models;
import java.sql.*;
import Utils.ConnexionDB;
import java.util.ArrayList;
import java.util.List;
public class rdvDao {
	public void ajouterRDV(RDV rdv) {
	    String sql = "INSERT INTO rdv (id_rdv, id_patient,date_rdv, heure,nom_patient) VALUES (?, ?,?, ?,?)";
	    try (Connection con = ConnexionDB.getConnection();
	         PreparedStatement stmt = con.prepareStatement(sql)) {
	        stmt.setString(1, rdv.getIdRDV());
	        stmt.setString(2, rdv.getIdPatient());
	        stmt.setString(3, rdv.getDateRDV());
	        stmt.setString(4, rdv.getHeure());
	        stmt.setString(5, rdv.getNomPatient());
	        stmt.executeUpdate();
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	    public void supprimerRDV(String idRDV) {
	        String sql = "DELETE FROM rdv WHERE id_rdv=?";
	        try (Connection con = ConnexionDB.getConnection();
	             PreparedStatement stmt = con.prepareStatement(sql)) {
	            stmt.setString(1, idRDV);
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public List<RDV> listerRDVParPatient(String nomPatient) {
	    	List<RDV> liste = new ArrayList<>();
	        String sql = "SELECT * FROM rdv WHERE nom_patient LIKE ?";

	        try (Connection con = ConnexionDB.getConnection();
		         PreparedStatement stmt = con.prepareStatement(sql)) {
	            stmt.setString(1, nomPatient+ "%");
	            ResultSet rs = stmt.executeQuery();
	            while (rs.next()) {
	                RDV rdv = new RDV(rs.getString("id_rdv"),rs.getString("id_patient"),rs.getString("nom_patient"),rs.getString("date_rdv"),rs.getString("heure"));
	                liste.add(rdv);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return liste;
	    }
	    public List<RDV> listerTousRDV() {
	        List<RDV> liste = new ArrayList<>();
	        String sql = "SELECT * FROM rdv";
	        try (Connection con = ConnexionDB.getConnection();
	             PreparedStatement stmt = con.prepareStatement(sql);
	             ResultSet rs = stmt.executeQuery()) {
	            while (rs.next()) {
	                RDV rdv = new RDV(rs.getString("id_rdv"),rs.getString("id_patient"),rs.getString("nom_patient"),rs.getString("date_rdv"),rs.getString("heure"));
	                liste.add(rdv);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return liste;
	    }

}
