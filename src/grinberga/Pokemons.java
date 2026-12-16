package grinberga;

import java.io.Serializable;
import javax.swing.ImageIcon;

public abstract class Pokemons implements Serializable {
	private static final long serialVersionUID = -3244452916550137295L;
	
	// Atribūti - visiem pokemoniem kopīgi
	protected String nosaukums, tips, treneris;
	protected int limenis, sakumaEnergija, energija, xp, id, energijasPaterins, attistibasLimenis;
	protected ImageIcon b;
	
	// Konstruktors
	protected Pokemons(String nosaukums, String tips, String treneris, 
			int limenis, int id, int energijasPaterins, int sakumaEnergija) {
		this.nosaukums = nosaukums;
		this.tips = tips;
		this.treneris = treneris;
		this.limenis = limenis;
		this.sakumaEnergija = sakumaEnergija;
		energija = sakumaEnergija+limenis*2;
		xp = 0;
		this.id = id;
		this.energijasPaterins = energijasPaterins;
		attistibasLimenis = 1;
		b = Metodes.iestatitBildi(nosaukums+".gif");
		
	}
	
	// Get metodes
	public String getNos() { return nosaukums; }
	public String getTips() { return tips; }
	public String getTreneris() { return treneris; }
	public int getLimenis() { return limenis; }
	public int getALimenis() { return attistibasLimenis; }
	public int getEnergija() { return energija; }
	public int getEnergijasP() { return energijasPaterins; }
	public int getSakEnergija() { return sakumaEnergija; }
	public int getXP() { return xp; }
	public int getID() { return id; }
	public ImageIcon getBilde() {return b;}
	
	// Set metode
	public void setEnergija(int energija) {this.energija = energija; }
	
	// Abstraktās metodes
	public abstract void dziedet();
	public abstract void trenet(String trenins);
	public abstract void attistit();
	public abstract int getHP();
	public abstract void setHP(int hp);
	public abstract int getMaxHP();
	
	public String unikalsInfo() { return ""; };
}
