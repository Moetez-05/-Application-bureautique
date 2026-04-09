package models;

public class ordonnance {
	private String idOrdonnace;
	private String idPatient;
	private String dateCreation;
	private String contenu;
	
	public ordonnance(String idOrdonnace,String idPatient, String dateCreation, String contenu) {
		super();
		this.idOrdonnace = idOrdonnace;
		this.idPatient = idPatient;
		this.dateCreation = dateCreation;
		this.contenu = contenu;
	}
	public String getIdOrdonnace() {
		return idOrdonnace;
	}
	public void setIdOrdonnace(String idOrdonnace) {
		this.idOrdonnace = idOrdonnace;
	}
	public String getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(String dateCreation) {
		this.dateCreation = dateCreation;
	}
	public String getContenu() {
		return contenu;
	}
	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
	public String getIdPatient() {
		return idPatient;
	}
	public void setIdPatient(String idPatient) {
		this.idPatient = idPatient;
	}
	
	
	

}
