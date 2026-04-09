package models;

public class utilisateur {
	private String nomUtilisateur;
	private String cin;
	public utilisateur(String nomUtilisateur,String cin) {
		this.nomUtilisateur=nomUtilisateur;
		this.cin=cin;
	}
	public String getNomUtilisateur() {
		return nomUtilisateur;
	}
	public void setNomUtilisateur(String nomUtilisateur) {
		this.nomUtilisateur = nomUtilisateur;
	}
	public String getCin() {
		return cin;
	}
	public void setCin(String cin) {
		this.cin = cin;
	}
	@Override
	public String toString() {
		return "utilisateur [nomUtilisateur=" + nomUtilisateur + ", cin=" + cin + "]";
	}
	

}
