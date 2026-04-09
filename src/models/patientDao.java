package models;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import Utils.ConnexionDB;public class patientDao {
	public void ajouterPatient(patient p) {
        String req = "INSERT INTO patient (id_patient,nom, prenom,date_naissance,genre,telephone) VALUES (?,?, ?, ?,?,?)";
        try (Connection con = ConnexionDB.getConnection();
             PreparedStatement stmt = con.prepareStatement(req)) {
        		stmt.setString(1,p.getIdPatient());
            stmt.setString(2,p.getNom());
            stmt.setString(3,p.getPrenom());
            stmt.setString(4,p.getDate_naiss());
            stmt.setString(5,p.getGenre());
            stmt.setString(6, p.getTelephone());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }}
        public void supprimerPatient(String idPatient) {
	        String sql = "DELETE FROM patient WHERE id_patient=?";
	        try (Connection con = ConnexionDB.getConnection();
	             PreparedStatement stmt = con.prepareStatement(sql)) {
	            stmt.setString(1, idPatient);
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }    
    }
        public List<patient> listerPatient(String ch) {
            List<patient> liste = new ArrayList<>();
            String sql = "SELECT * FROM patient WHERE nom LIKE ?";
            try (Connection con = ConnexionDB.getConnection();
                 PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, ch + "%"); 
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        patient p = new patient(rs.getString("id_patient"),rs.getString("nom"),rs.getString("prenom"),rs.getString("date_naissance"),rs.getString("genre"),rs.getString("telephone"));
                        liste.add(p);
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return liste;
        }
        public String returnNom(String idPatient) {
            String nom = "";
            String sql = "SELECT nom FROM patient WHERE id_patient = ?";
            try (Connection con = ConnexionDB.getConnection();
                 PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, idPatient);
                ResultSet rs = stmt.executeQuery();
                if(rs.next()) {
                    nom = rs.getString("nom");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return nom;
        }
        public String returnprenom(String idPatient) {
            String nom = "";
            String sql = "SELECT prenom FROM patient WHERE id_patient = ?";
            try (Connection con = ConnexionDB.getConnection();
                 PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, idPatient);
                ResultSet rs = stmt.executeQuery();
                if(rs.next()) {
                    nom = rs.getString("prenom");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return nom;
        }
}
