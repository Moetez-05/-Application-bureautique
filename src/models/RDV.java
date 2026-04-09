package models;

import java.time.LocalDate;
import java.time.LocalTime;

public class RDV {
    private String idRDV;
    private String idPatient;
    private String nomPatient;

    private String dateRDV;
    private String heure;

    public RDV(String idRDV, String idPatient,String nomPatient,String dateRDV, String heure) {
        this.idRDV = idRDV;
        this.idPatient = idPatient;
        this.nomPatient=nomPatient;
        this.dateRDV = dateRDV;
        this.heure = heure;
    }
    public String getIdRDV() { 
    		return idRDV;
    		}
    public String getIdPatient() { 
    		return idPatient;
    		}
    public String getDateRDV() {
    		return dateRDV; 
    		}
    public String getHeure() { 
    		return heure; 
    		}
	public String getNomPatient() {
		return nomPatient;
	}
	public void setNomPatient(String nomPatient) {
		this.nomPatient = nomPatient;
	}
    
}
