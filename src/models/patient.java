package models;

public class patient {
	private String idPatient;
	private String nom;
	private String prenom;
	private String genre;
	private String date_naiss;
	private String telephone;
	public patient(String idPatient,String nom,String prenom,String date_naiss,String genre,String telephone){
		this.idPatient=idPatient;
		this.nom=nom;
		this.prenom=prenom;
		this.genre=genre;
		this.date_naiss=date_naiss;
		this.telephone=telephone;
	}
	
	public String getIdPatient() {
		return idPatient;
	}
	public void setIdPatient(String idPatient) {
		this.idPatient = idPatient;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public String getDate_naiss() {
		return date_naiss;
	}
	public void setDate_naiss(String date_naiss) {
		this.date_naiss = date_naiss;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	@Override
	public String toString() {
		return "patient :[idPatient=" + idPatient + ", nom=" + nom + ", prenom=" + prenom + ", genre=" + genre
				+ ", date_naiss=" + date_naiss + ", telephone=" + telephone + "]";
	}
	
	
	

}
