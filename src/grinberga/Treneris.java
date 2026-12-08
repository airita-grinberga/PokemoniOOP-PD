package grinberga;

import java.io.Serializable;

public class Treneris implements Serializable  {
	private static final long serialVersionUID = 3744758414438349093L;
	
	//Atribūti
	private String lietotajvards, parole, vards, uzvards;
	private int id;

	
	public Treneris() {}
	
	//Get metodes
	public String getVards() {
		return vards;
	}
	
	public String getUzvards() {
		return uzvards;
	}
	
	public String getLvards() {
		return lietotajvards;
	}
	
	public String getParole() {
		return parole;
	}
	
	public int getId() {
		return id;
	}
	
	//Set metodes
	public void setVards(String vards) {
		this.vards = vards;
	}
	
	public void setUzvards(String uzvards) {
		this.uzvards = uzvards;
	}
	
	public void setLvards(String lietotajvards) {
		this.lietotajvards = lietotajvards;
	}
	
	public void setParole(String parole) {
		this.parole = parole;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
}
