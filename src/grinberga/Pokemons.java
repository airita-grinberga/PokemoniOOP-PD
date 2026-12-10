package grinberga;

import java.io.Serializable;

public abstract class Pokemons implements Serializable {
	private static final long serialVersionUID = -3244452916550137295L;
	
	// Atribūti - visiem pokemoniem kopīgi
	private String nosaukums, tips, treneris;
	private int limenis, hp, sakumaEnergija, energija, xp, id, energijasPaterins;
	
	// Konstruktors
	protected Pokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		this.nosaukums = nosaukums;
		this.tips = tips;
		this.treneris = treneris;
		this.limenis = limenis;
		hp = 100+(limenis*10); // HP aprēķina formula
		this.sakumaEnergija = sakumaEnergija;
		energija = sakumaEnergija+limenis*2;
		xp = 0;
		this.id = id;
		this.energijasPaterins = energijasPaterins;
		
	}
	
	// Get metodes
	public String getNos() { return nosaukums; }
	public String getTips() { return tips; }
	public String getTreneris() { return treneris; }
	public int getLimenis() { return limenis; }
	public int getHP() { return hp; }
	public int getEnergija() { return energija; }
	public int getEnergijasP() { return energijasPaterins; }
	public int getSakEnergija() { return sakumaEnergija; }
	public int getXP() { return xp; }
	public int getID() { return id; }
	
	// Metodes
	public abstract String unikalsInfo();
}
